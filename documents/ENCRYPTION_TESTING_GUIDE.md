# Encryption Testing Guide

## Quick Test Checklist

### 1. First Run Test
```
Steps:
1. Uninstall app completely
2. Install fresh build
3. Launch app
4. Create player profile with name and emoji
5. Verify data persists after app restart

Expected Result: ✅ Player data saved and retrieved correctly
```

### 2. Upgrade Test (Migration)
```
Steps:
1. Install old version (without encryption)
2. Create player profile
3. Install new version (with encryption)
4. Launch app
5. Verify player data still exists
6. Verify data is now encrypted

Expected Result: ✅ Data migrated seamlessly, no data loss
```

### 3. Data Persistence Test
```
Steps:
1. Launch app
2. Create player: name="TestKid", emoji="🦁"
3. Close app completely
4. Reopen app
5. Verify player name and emoji displayed

Expected Result: ✅ Data persists across app restarts
```

### 4. Encryption Verification Test
```
Steps:
1. Launch app with debugger
2. Navigate to: Device File Explorer → data/data/com.nishaantech.mathwiz/shared_prefs
3. Open encrypted_player_prefs.xml
4. Verify data is NOT readable (encrypted)

Expected Result: ✅ Data appears as encrypted binary, not plain text
```

### 5. Clear Data Test
```
Steps:
1. Launch app
2. Create player profile
3. Go to Settings → Apps → MathWiz → Storage → Clear Data
4. Reopen app
5. Verify player data is gone

Expected Result: ✅ Data cleared successfully
```

### 6. Multiple Players Test
```
Steps:
1. Create player 1: name="Alice", emoji="🐱"
2. Close app
3. Reopen app
4. Verify player 1 data
5. (If multi-player supported) Create player 2
6. Verify both players' data encrypted

Expected Result: ✅ Multiple player data encrypted independently
```

### 7. API Level Compatibility Test
```
Test on multiple Android versions:
- API 21 (Android 5.0) - Software-backed keys
- API 23 (Android 6.0) - Hardware-backed keys available
- API 28 (Android 9.0) - Modern hardware backing
- API 31 (Android 12.0) - Latest security features
- API 33 (Android 13.0) - Current standard

Expected Result: ✅ Works on all API levels
```

### 8. Device Theft Scenario Test
```
Steps:
1. Create player profile
2. Extract device storage (via adb or physical access)
3. Try to read encrypted_player_prefs.xml
4. Attempt to decrypt without Keystore access

Expected Result: ✅ Data unreadable without device Keystore
```

### 9. Tamper Detection Test
```
Steps:
1. Create player profile
2. Extract encrypted_player_prefs.xml
3. Modify encrypted data (change a few bytes)
4. Reopen app
5. Verify app detects tampering

Expected Result: ✅ App detects tampering, handles gracefully
```

### 10. Performance Test
```
Steps:
1. Create player profile
2. Measure time to save player data
3. Measure time to load player data
4. Repeat 100 times
5. Calculate average

Expected Result: ✅ <1ms per operation, no noticeable lag
```

## Debugging Commands

### View Encrypted Preferences
```bash
# Connect to device
adb shell

# Navigate to app data
cd /data/data/com.nishaantech.mathwiz/shared_prefs

# List files
ls -la

# View encrypted file (will show encrypted binary)
cat encrypted_player_prefs.xml
```

### Clear Encrypted Data
```bash
adb shell pm clear com.nishaantech.mathwiz
```

### View App Logs
```bash
adb logcat | grep "MathWiz\|PlayerRepository\|EncryptedDataStore"
```

### Check Keystore
```bash
adb shell "keytool -list -v -keystore /data/misc/keystore/user_0/KEYS.BKP"
```

## Expected Behavior

### Successful Encryption
```
✅ Data saved: Player name "Alice" → encrypted binary
✅ Data loaded: Encrypted binary → "Alice"
✅ Tamper detected: Modified data → decryption fails
✅ Key stored: Android Keystore → hardware-backed (API 23+)
```

### Error Handling
```
✅ Migration error → App continues with encrypted storage
✅ Decryption error → Returns default value, logs error
✅ Keystore error → Falls back to software-backed key
✅ Storage error → Graceful error handling, no crash
```

## Common Issues & Solutions

### Issue: "Keystore not available"
**Solution**: 
- Ensure device has Android 5.0+ (API 21+)
- Check if Keystore service is running: `adb shell service list | grep keystore`
- Restart device if needed

### Issue: "Data not persisting"
**Solution**:
- Check if migration completed: Look for `migration_completed` key
- Verify EncryptedDataStoreManager is injected correctly
- Check logcat for errors

### Issue: "Decryption fails after update"
**Solution**:
- Ensure migration logic ran on first launch
- Check if Keystore key was rotated
- Clear app data and reinstall if needed

### Issue: "Performance degradation"
**Solution**:
- AES-256-GCM is hardware-accelerated, should be <1ms
- Check if running on emulator (slower than device)
- Profile with Android Profiler to identify bottleneck

## Security Verification Checklist

- [ ] Data is encrypted in SharedPreferences
- [ ] Master key is stored in Android Keystore
- [ ] Key is hardware-backed on API 23+ devices
- [ ] GCM authentication prevents tampering
- [ ] Migration from unencrypted to encrypted works
- [ ] Error handling doesn't expose sensitive data
- [ ] No plaintext data in logs
- [ ] No plaintext data in crash reports
- [ ] Encryption works on all supported API levels

## Performance Benchmarks

### Expected Performance
```
Operation          | Time      | Notes
-------------------|-----------|------------------
Save String        | <1ms      | Hardware accelerated
Load String        | <1ms      | Hardware accelerated
Save Boolean       | <0.5ms    | Faster than string
Load Boolean       | <0.5ms    | Faster than string
Clear All          | <5ms      | Clears all keys
Migration (first)  | <100ms    | One-time operation
```

## Compliance Verification

### OWASP Mobile Top 10
- [x] M2: Insecure Data Storage - FIXED (AES-256-GCM)
- [x] M4: Insecure Authentication - IMPROVED
- [x] M9: Reverse Engineering - IMPROVED

### GDPR Requirements
- [x] Data Protection: Encryption at rest
- [x] Data Minimization: Only necessary data
- [x] Integrity: GCM authentication
- [x] Confidentiality: AES-256-GCM

### COPPA Requirements (Kids Online Privacy)
- [x] Parental Consent: Encrypted
- [x] Child Data: Protected with strong encryption
- [x] No Unencrypted Sensitive Data

## Next Steps After Testing

1. **If all tests pass**:
   - Prepare release notes
   - Update privacy policy
   - Deploy to production

2. **If issues found**:
   - Document issue
   - Check error logs
   - Fix and retest
   - Update this guide

3. **Post-Deployment**:
   - Monitor crash reports
   - Monitor user feedback
   - Plan Phase 2 enhancements (database encryption)
