package com.nishaantech.mathwiz.util

/**
 * ✅ FIX #38: Chapter ID Standardization Utility
 * 
 * ISSUE: Math chapters use custom IDs (num, add, sub, mul, div, frac, len, wgt, time, money, shapes)
 * while all other subjects use underscore-separated IDs (eng_, comp_, evs_, gk_, hindi_, lr_)
 * 
 * SOLUTION: This utility provides:
 * 1. Consistent chapter ID prefix detection
 * 2. Subject identification from chapter ID
 * 3. Documentation of the inconsistency for future refactoring
 * 
 * NOTE: We do NOT change the actual chapter IDs in JSON because:
 * - It would break existing user progress data
 * - Users' saved quiz results reference these IDs
 * - Migration would be complex and error-prone
 * 
 * FUTURE REFACTORING: When doing a major version update with data migration,
 * standardize Math chapter IDs to use "math_" prefix:
 * - num → math_ch01
 * - add → math_ch02
 * - sub → math_ch03
 * - mul → math_ch04
 * - div → math_ch05
 * - frac → math_ch06
 * - len → math_ch07
 * - wgt → math_ch08
 * - time → math_ch09
 * - money → math_ch10
 * - shapes → math_ch11
 */
object ChapterIdStandardizer {
    
    /**
     * Get the subject prefix from a chapter ID
     * Returns empty string for Math (custom IDs), or the prefix for other subjects
     */
    fun getSubjectPrefix(chapterId: String): String {
        return when {
            chapterId in listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes") -> ""  // Math
            chapterId.startsWith("eng_") -> "eng_"
            chapterId.startsWith("comp_") -> "comp_"
            chapterId.startsWith("evs_") -> "evs_"
            chapterId.startsWith("gk_") -> "gk_"
            chapterId.startsWith("hindi_") -> "hindi_"
            chapterId.startsWith("lr_") -> "lr_"
            chapterId.startsWith("reason_") -> "reason_"
            else -> ""
        }
    }
    
    /**
     * Identify subject from chapter ID
     */
    fun getSubjectFromChapterId(chapterId: String): String {
        return when {
            chapterId in listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes") -> "MATHEMATICS"
            chapterId.startsWith("eng_") -> "ENGLISH_GRAMMAR"
            chapterId.startsWith("comp_") -> "COMPUTER"
            chapterId.startsWith("evs_") -> "ENVIRONMENTAL_STUDIES"
            chapterId.startsWith("gk_") -> "GENERAL_KNOWLEDGE"
            chapterId.startsWith("hindi_") -> "HINDI"
            chapterId.startsWith("lr_") || chapterId.startsWith("reason_") -> "LOGICAL_REASONING"
            else -> "UNKNOWN"
        }
    }
    
    /**
     * Check if chapter ID uses underscore convention
     * Math chapters return false (custom IDs)
     * All other subjects return true
     */
    fun usesUnderscoreConvention(chapterId: String): Boolean {
        return chapterId.contains("_")
    }
    
    /**
     * Get all Math chapter IDs (for reference and validation)
     */
    fun getMathChapterIds(): List<String> {
        return listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes")
    }
    
    /**
     * Documentation: Chapter ID Naming Convention
     * 
     * CURRENT STATE (Inconsistent):
     * - Math: num, add, sub, mul, div, frac, len, wgt, time, money, shapes (custom short IDs)
     * - English: eng_sentences, eng_nouns, eng_articles, ... (underscore-separated)
     * - Computer: comp_ch01, comp_ch02, ... (underscore + chapter number)
     * - EVS: evs_about_me, evs_my_family, ... (underscore-separated)
     * - GK: gk_ch1, gk_ch2, ... (underscore + chapter number)
     * - Hindi: hindi_varna, hindi_shabd, ... (underscore-separated)
     * - Reasoning: lr_ch01, lr_ch02, ... (underscore + chapter number)
     * 
     * RECOMMENDED FUTURE STATE (Consistent):
     * - All subjects use: {subject_prefix}_{identifier}
     * - Math: math_ch01, math_ch02, ... (standardized)
     * - English: eng_ch01, eng_ch02, ... (standardized)
     * - Computer: comp_ch01, comp_ch02, ... (already consistent)
     * - EVS: evs_ch01, evs_ch02, ... (standardized)
     * - GK: gk_ch01, gk_ch02, ... (already consistent)
     * - Hindi: hindi_ch01, hindi_ch02, ... (standardized)
     * - Reasoning: lr_ch01, lr_ch02, ... (already consistent)
     * 
     * MIGRATION STRATEGY:
     * 1. Create data migration in PlayerRepository
     * 2. Map old chapter IDs to new standardized IDs
     * 3. Update all saved progress records
     * 4. Update JSON files with new chapter IDs
     * 5. Increment app version to major version (e.g., 2.0.0)
     * 6. Test thoroughly with existing user data
     */
}
