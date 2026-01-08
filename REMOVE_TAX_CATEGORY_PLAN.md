# Plan: Remove Tax Category Feature

**Date:** 2026-01-08  
**Goal:** Completely remove all tax category functionality from Dash Wallet

## Overview

The tax category feature is deeply integrated throughout the codebase with 4 category types:
- Income
- Expense
- Transfer-in
- Transfer-out

This plan outlines the systematic removal of all tax category code, UI, data models, and configurations.

---

## Phase 1: UI Layer (9 files)

### Files to Delete Entirely
- `wallet/src/de/schildbach/wallet/ui/transactions/TaxCategoryExplainerDialogFragment.kt`
- `wallet/src/de/schildbach/wallet/ui/transactions/ChangeTaxCategoryExplainerDialogFragment.kt`
- `wallet/res/layout/dialog_tax_category_explainer.xml`
- `wallet/res/layout/dialog_change_tax_category_explainer.xml`

### Files to Modify
- `wallet/res/layout/transaction_result_content.xml`
  - Remove lines 298-342: Tax category card UI
  - Views to remove: `open_tax_category_card`, `tax_category_label`, `tax_category_layout`, `tax_category`, `tax_category_icon`

- `wallet/res/layout/dialog_transaction_metadata.xml`
  - Remove lines 120-149: Tax category section

- `wallet/src/de/schildbach/wallet/ui/transactions/TransactionResultActivity.kt`
  - Remove lines 160, 242: Tax category layout click listeners
  - Remove lines 256-258: `viewOnTaxCategory()` method

- `wallet/src/de/schildbach/wallet/ui/transactions/TransactionDetailsDialogFragment.kt`
  - Remove lines 177, 209-211: Tax category toggle

- `wallet/src/de/schildbach/wallet/ui/transactions/TransactionResultViewBinder.kt`
  - Remove lines 64-68: Tax category name mappings
  - Remove lines 218-234: Tax category display logic
  - Remove line 320: Tax category card visibility

- `wallet/src/de/schildbach/wallet/ui/main/WalletFragment.kt`
  - Remove lines 218-232: Tax category explainer dialog logic

- `wallet/src/de/schildbach/wallet/ui/more/TransactionMetadataSettingsScreen.kt`
  - Remove lines 217-221: Checkbox for saving tax categories

---

## Phase 2: Business Logic (2 files)

- `wallet/src/de/schildbach/wallet/ui/TransactionResultViewModel.kt`
  - Remove lines 117-139: `toggleTaxCategory()` method

- `wallet/src/de/schildbach/wallet/ui/more/TransactionMetadataSettingsViewModel.kt`
  - Remove tax category filtering logic

---

## Phase 3: Service Layer (2 files)

- `common/src/main/java/org/dash/wallet/common/services/TransactionMetadataProvider.kt`
  - Remove line 34: `setTransactionTaxCategory()` method
  - Remove lines 80-119: Address marking methods with tax categories

- `wallet/src/de/schildbach/wallet/service/WalletTransactionMetadataProvider.kt`
  - Remove line 94: `getTransactionTaxCategory()`
  - Remove line 129: Platform tax category conversion
  - Remove lines 221-225: `setTransactionTaxCategory()` implementation
  - Remove line 256: Tax category merging logic
  - Remove lines 326, 332: Default expense tax category assignment
  - Remove lines 429-440: Default tax category logic for transfers
  - Remove lines 500-506: Address metadata tax category lookup
  - Remove lines 549-578: Address marking with tax categories

---

## Phase 4: Database Layer (5 files)

### DAOs to Modify
- `wallet/src/de/schildbach/wallet/database/dao/TransactionMetadataDao.kt`
  - Remove lines 60-61: `updateTaxCategory()` method

- `wallet/src/de/schildbach/wallet/database/dao/TransactionMetadataChangeCacheDao.kt`
  - Remove lines 56-63: `insertTaxCategory()` method
  - Remove lines 102-111: Tax category parameter from `markGiftCardTx()`
  - Remove tax category from all query methods

- `wallet/src/de/schildbach/wallet/database/dao/AddressMetadataDao.kt`
  - Remove line 41: Tax category parameter from `markAddress()`

### Entities to Modify
- `common/src/main/java/org/dash/wallet/common/data/entity/TransactionMetadata.kt`
  - Remove `taxCategory: TaxCategory?` field
  - Remove `defaultTaxCategory` computed property

- `common/src/main/java/org/dash/wallet/common/data/entity/AddressMetadata.kt`
  - Remove `taxCategory: TaxCategory` field

- `wallet/src/de/schildbach/wallet/database/entity/TransactionMetadataDocument.kt`
  - Remove taxCategory field

- `wallet/src/de/schildbach/wallet/database/entity/TransactionMetadataCacheItem.kt`
  - Remove taxCategory field

---

## Phase 5: Core Models (1 file)

### File to Delete Entirely
- `common/src/main/java/org/dash/wallet/common/data/TaxCategory.kt`

---

## Phase 6: Export/Reporting (4 files)

### Files to Delete Entirely
- `wallet/src/de/schildbach/wallet/transactions/TaxBitExporter.kt`

### Files to Modify
- `wallet/src/de/schildbach/wallet/transactions/TransactionExporter.kt`
  - Remove lines 84-91: `taxCategory` export function

- `wallet/src/de/schildbach/wallet/transactions/CSVExporter.kt`
  - Remove line 29: `taxCategories: List<String>` parameter

- `wallet/src/de/schildbach/wallet/ui/more/ToolsViewModel.kt`
  - Remove lines 30, 86: TaxBitExporter usage

- `wallet/src/de/schildbach/wallet/util/WalletUtils.java`
  - Remove line 204: Comment about TaxBit CSV format

---

## Phase 7: Configuration (2 files)

- `common/src/main/java/org/dash/wallet/common/Configuration.java`
  - Remove lines 91-92: Preference keys for tax category explainer
  - Remove lines 486-500: Tax category explainer methods
    - `getHasDisplayedTaxCategoryExplainer()`
    - `setHasDisplayedTaxCategoryExplainer()`
    - `getTaxCategoryInstallTime()`
    - `setTaxCategoryInstallTime()`

- `wallet/src/de/schildbach/wallet/ui/dashpay/utils/DashPayConfig.kt`
  - Remove line 45: `saveTaxCategory: Boolean` field
  - Remove line 54: `shouldSaveTaxCategory()` method
  - Remove lines 66, 72: Tax category validation
  - Remove lines 118, 181, 197, 209: DataStore keys and persistence

---

## Phase 8: Platform Sync (1 file)

- `wallet/src/de/schildbach/wallet/service/platform/PlatformSyncService.kt`
  - Remove lines 918-928: Platform tax category synchronization logic

---

## Phase 9: String Resources (20+ files)

### English (Primary)
- `wallet/res/values/strings-extra.xml`
  - Remove lines 236-241: Tax category labels
  - Remove lines 437-446: Reclassify transactions strings

- `wallet/res/values/strings-dashpay.xml`
  - Remove lines 479, 484: Transaction metadata tax category settings

- `wallet/res/values/strings.xml`
  - Remove line 312: Tax reporting message
  - Remove line 318: ZenLedger export subtitle

### Localized Strings (Remove from all)
- Chinese: `wallet/res/values-zh/strings-extra.xml`, `values-zh/strings-dashpay.xml`
- Chinese Traditional: `wallet/res/values-zh-rTW/strings-extra.xml`, `values-zh-rTW/strings-dashpay.xml`
- Ukrainian: `wallet/res/values-uk/strings-extra.xml`
- Thai: `wallet/res/values-th/strings-extra.xml`
- Turkish: `wallet/res/values-tr/strings-extra.xml`
- Russian: `wallet/res/values-ru/strings-extra.xml`, `values-ru/strings-dashpay.xml`
- Romanian: `wallet/res/values-ro/strings-extra.xml`
- Slovak: `wallet/res/values-sk/strings-extra.xml`, `values-sk/strings-dashpay.xml`
- Polish: `wallet/res/values-pl/strings-extra.xml`, `values-pl/strings-dashpay.xml`
- Portuguese: `wallet/res/values-pt/strings-extra.xml`
- Vietnamese: `wallet/res/values-vi/strings-extra.xml`
- Serbian: `wallet/res/values-sr/strings-extra.xml`

---

## Phase 10: Database Migration (NEW FILES)

### Database Schema Changes Required

Current schema version: 15

**Tables to modify:**
1. `transaction_metadata` - Drop column `taxCategory`
2. `address_metadata` - Drop column `taxCategory`
3. `transaction_metadata_cache` - Drop column `taxCategory`
4. `transaction_metadata_platform` - Drop column `taxCategory`

### Migration File to Create
- `wallet/src/de/schildbach/wallet/database/AppDatabase.kt`
  - Increment version from 15 to 16
  - Add migration MIGRATION_15_16

### New Schema File to Create
- `wallet/schemas/de.schildbach.wallet.database.AppDatabase/16.json`
  - Copy from version 15, remove taxCategory columns

---

## Phase 11: Cleanup (3 files)

- `wallet/src/de/schildbach/wallet/ui/more/ContactSupportViewModel.kt`
  - Remove line 274: Tax category from debug output

- `wallet/androidTest/de/schildbach/wallet/transactions/TransactionExportTest.kt`
  - Remove line 79: TaxBitExporter test

- `wallet/androidTest/de/schildbach/wallet/database/DatabaseMigrationTest.kt`
  - Remove lines 163-165: Address metadata tests with tax category

---

## Summary Statistics

**Files to Delete:** 5
- TaxCategory.kt
- TaxBitExporter.kt
- TaxCategoryExplainerDialogFragment.kt
- ChangeTaxCategoryExplainerDialogFragment.kt
- 2 dialog layout XML files

**Files to Modify:** ~40+
- UI Components: 9 files
- Business Logic: 2 files
- Service Layer: 2 files
- Database Layer: 8 files
- Export/Reporting: 3 files
- Configuration: 2 files
- Platform Sync: 1 file
- String Resources: 20+ files
- Tests: 2 files

**Estimated Lines Removed:** ~2,000+

**Database Changes:**
- Schema version bump: 15 → 16
- Drop 4 columns from 4 tables
- Migration script required (USER MUST RUN)

---

## Breaking Changes

1. **TaxBit Export Feature:** Completely removed
2. **Tax Category UI:** All UI elements removed
3. **Platform Sync:** Tax category sync removed
4. **Address Metadata:** Tax category classification removed
5. **Database Schema:** Breaking change requiring migration

---

## Implementation Order

Execute phases in order 1-11 to minimize compilation errors:
1. UI Layer (remove user-facing features)
2. Business Logic (remove view model logic)
3. Service Layer (remove service methods)
4. Database Layer (remove data access)
5. Core Models (remove enum)
6. Export/Reporting (remove export features)
7. Configuration (remove settings)
8. Platform Sync (remove sync logic)
9. String Resources (cleanup strings)
10. Database Migration (schema changes)
11. Cleanup (tests and debug)

---

## Notes

- Database migration will be created but NOT executed automatically
- User must run migration manually after deployment
- All localized strings across 15+ languages will be cleaned up
- TaxBit integration completely removed (no replacement)
- No rollback plan - this is a one-way removal

---

**Status:** Ready for execution
