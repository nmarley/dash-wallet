/*
 * Copyright (c) 2022. Dash Core Group.
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package org.dash.wallet.common.services

import android.graphics.Bitmap
import com.google.zxing.BarcodeFormat
import kotlinx.coroutines.flow.Flow
import org.bitcoinj.core.Sha256Hash
import org.bitcoinj.core.Transaction
import org.dash.wallet.common.data.PresentableTxMetadata
import org.dash.wallet.common.data.entity.ExchangeRate
import org.dash.wallet.common.data.entity.GiftCard
import org.dash.wallet.common.data.entity.TransactionMetadata

interface TransactionMetadataProvider {
    suspend fun setTransactionMetadata(transactionMetadata: TransactionMetadata)
    suspend fun importTransactionMetadata(txId: Sha256Hash)

    suspend fun setTransactionType(txId: Sha256Hash, type: Int, isSyncingPlatform: Boolean = false)
    suspend fun setTransactionExchangeRate(txId: Sha256Hash, exchangeRate: ExchangeRate, isSyncingPlatform: Boolean = false)
    suspend fun setTransactionMemo(txId: Sha256Hash, memo: String, isSyncingPlatform: Boolean = false)
    suspend fun setTransactionService(txId: Sha256Hash, service: String, isSyncingPlatform: Boolean = false)
    suspend fun setTransactionSentTime(txId: Sha256Hash, timestamp: Long, isSyncingPlatform: Boolean = false)
    suspend fun syncPlatformMetadata(
        txId: Sha256Hash,
        metadata: TransactionMetadata,
        giftCard: GiftCard?,
        iconUrl: String?
    )

    /**
     * Checks for missing data in the metadata cache vs the Transaction and ensures that both
     * are the same.
     *
     * @param tx The transaction to sync with the transaction metadata cache
     */
    suspend fun syncTransaction(tx: Transaction)
    fun syncTransactionBlocking(tx: Transaction)

    suspend fun getTransactionMetadata(txId: Sha256Hash): TransactionMetadata?
    fun observeTransactionMetadata(txId: Sha256Hash): Flow<TransactionMetadata?>

    /**
     * Mark a transaction as DashSpend gift card expense with an icon
     */
    suspend fun markGiftCardTransaction(txId: Sha256Hash, service: String, iconUrl: String?)
    suspend fun updateGiftCardMetadata(giftCard: GiftCard)
    suspend fun updateGiftCardBarcode(txId: Sha256Hash, barcodeValue: String, barcodeFormat: BarcodeFormat)

    suspend fun getAllTransactionMetadata(): List<TransactionMetadata>

    fun observePresentableMetadata(): Flow<Map<Sha256Hash, PresentableTxMetadata>>
    suspend fun getIcon(iconId: Sha256Hash): Bitmap?

    /**
     * check if the tx metadata table has metadata for the given tx.
     */
    suspend fun exists(txId: Sha256Hash): Boolean

    // Reset methods
    suspend fun clear()
}
