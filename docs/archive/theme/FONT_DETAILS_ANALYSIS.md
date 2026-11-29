# 📱 Font Details Analysis - Two Screens

**Date**: April 30, 2026  
**Status**: Analysis Only (No Changes Made)

---

## Screen 1: Home Screen - Subject Card

### Location
`app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeScreen.kt` (Lines 680-800)

### Heading (Subject Name)
**Example**: "Computer", "English Grammar", "Environmental Studies"

| Property | Value |
|----------|-------|
| **Font Family** | FredokaOneFontFamily |
| **Font Size** | 22sp |
| **Font Weight** | Bold (700) |
| **Color** | theme.colors.textPrimary (Dark) |
| **Text Align** | Left |

**Code Reference**:
```kotlin
Text(
    text = subject,
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)
```

### Tagline (Chapter Count)
**Example**: "8 chapters • 32 sets"

| Property | Value |
|----------|-------|
| **Font Family** | NunitoFontFamily |
| **Font Size** | 11sp |
| **Font Weight** | Bold (700) |
| **Color** | theme.colors.textSecond (Medium Gray) |
| **Text Align** | Left |

**Code Reference**:
```kotlin
Text(
    text = "${chapters.size} chapters  •  $totalSets sets",
    style = TextStyle(
        fontFamily = NunitoFontFamily,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textSecond,
    ),
)
```

---

## Screen 2: Chapter Detail Screen - Chapter Header

### Location
`app/src/main/java/com/nishaantech/mathwiz/ui/chapterdetail/ChapterDetailScreen.kt` (Lines 100-130)

### Heading (Chapter Name)
**Example**: "Introduction to Computers", "Parts of Computer", "Uses of Computer"

| Property | Value |
|----------|-------|
| **Font Family** | FredokaOneFontFamily |
| **Font Size** | 28sp |
| **Font Weight** | ExtraBold (900) |
| **Color** | theme.colors.textPrimary (Dark) |
| **Text Align** | Left |

**Code Reference**:
```kotlin
Text(
    text = chapter.name,
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontSize = 28.sp,
        fontWeight = FontWeight.ExtraBold,
        color = theme.colors.textPrimary,
    ),
)
```

### Tagline (Chapter Metadata)
**Example**: "Grade 2 • 4 Sets • What is a computer"

| Property | Value |
|----------|-------|
| **Font Family** | NunitoFontFamily |
| **Font Size** | 14sp |
| **Font Weight** | Bold (700) |
| **Color** | theme.colors.textSecond (Medium Gray) |
| **Text Align** | Left |

**Code Reference**:
```kotlin
Text(
    text = "Grade 2 \u00B7 4 Sets \u00B7 ${chapter.subtitle}",
    style = TextStyle(
        fontFamily = NunitoFontFamily,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textSecond,
    ),
)
```

---

## 📊 Comparison Table

| Element | Screen 1 (Subject Card) | Screen 2 (Chapter Detail) |
|---------|------------------------|--------------------------|
| **Heading Font** | FredokaOne | FredokaOne |
| **Heading Size** | 22sp | 28sp |
| **Heading Weight** | Bold | ExtraBold |
| **Tagline Font** | Nunito | Nunito |
| **Tagline Size** | 11sp | 14sp |
| **Tagline Weight** | Bold | Bold |

---

## 🎨 Font Families

### FredokaOne (Headings)
- Used for: Subject names, chapter names, titles
- Weights: Bold (700), ExtraBold (900)
- Sizes: 22sp (subject), 28sp (chapter)

### Nunito (Body/Taglines)
- Used for: Descriptions, metadata, taglines
- Weights: Bold (700), SemiBold (600)
- Sizes: 11sp (subject tagline), 14sp (chapter tagline)

---

## 🎯 Key Observations

### Screen 1: Subject Card (Home Screen)
- **Heading**: 22sp Bold FredokaOne
- **Tagline**: 11sp Bold Nunito
- **Ratio**: 2:1 (heading is 2x larger)
- **Purpose**: List view of subjects
- **Hierarchy**: Moderate emphasis

### Screen 2: Chapter Detail (Chapter Screen)
- **Heading**: 28sp ExtraBold FredokaOne
- **Tagline**: 14sp Bold Nunito
- **Ratio**: 2:1 (heading is 2x larger)
- **Purpose**: Detail view of single chapter
- **Hierarchy**: Strong emphasis (ExtraBold vs Bold)

---

## 📝 Summary

### Screen 1 - Subject Card
```
Heading:  FredokaOne, 22sp, Bold
Tagline:  Nunito, 11sp, Bold
```

### Screen 2 - Chapter Detail
```
Heading:  FredokaOne, 28sp, ExtraBold
Tagline:  Nunito, 14sp, Bold
```

---

**Status**: ✅ Analysis Complete  
**Ready for**: User Review & Approval  
**Next Step**: Awaiting user instructions for changes

