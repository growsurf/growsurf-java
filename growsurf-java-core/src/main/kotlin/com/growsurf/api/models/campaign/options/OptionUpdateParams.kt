// File generated from our OpenAPI spec by Stainless.

package com.growsurf.api.models.campaign.options

import com.growsurf.api.core.JsonValue
import com.growsurf.api.core.Params
import com.growsurf.api.core.http.Headers
import com.growsurf.api.core.http.QueryParams
import com.growsurf.api.core.toImmutable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates a program's Options configuration (the dashboard Program Editor's Options tab). Only the
 * fields you send are changed; anything you leave out is untouched. Documented fields have typed
 * setters. The contract remains open to future options, which can use
 * [Builder.putAdditionalBodyProperty].
 */
class OptionUpdateParams
private constructor(
    private val id: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
    private val additionalBodyProperties: Map<String, JsonValue>,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /** The partial Options configuration body properties to send with the request. */
    fun _additionalBodyProperties(): Map<String, JsonValue> = additionalBodyProperties

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): OptionUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [OptionUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OptionUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()
        private var additionalBodyProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(optionUpdateParams: OptionUpdateParams) = apply {
            id = optionUpdateParams.id
            additionalHeaders = optionUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = optionUpdateParams.additionalQueryParams.toBuilder()
            additionalBodyProperties = optionUpdateParams.additionalBodyProperties.toMutableMap()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        fun affiliateApplicationMode(value: CampaignOptionsAffiliateApplicationMode) = apply {
            additionalBodyProperties["affiliateApplicationMode"] = JsonValue.from(value)
        }

        fun affiliateReapplicationPolicy(value: CampaignOptionsAffiliateReapplicationPolicy) =
            apply {
                additionalBodyProperties["affiliateReapplicationPolicy"] = JsonValue.from(value)
            }

        fun affiliateReapplicationCooldownDays(value: Long) = apply {
            additionalBodyProperties["affiliateReapplicationCooldownDays"] = JsonValue.from(value)
        }

        fun affiliateApplicationReviewEstimateBusinessDays(value: Long?) = apply {
            additionalBodyProperties["affiliateApplicationReviewEstimateBusinessDays"] =
                JsonValue.from(value)
        }

        fun requireManualRewardApproval(value: Boolean) = apply {
            additionalBodyProperties["requireManualRewardApproval"] = JsonValue.from(value)
        }

        fun autoFulfillRewards(value: Boolean) = apply {
            additionalBodyProperties["autoFulfillRewards"] = JsonValue.from(value)
        }

        fun requireManualFraudApproval(value: Boolean) = apply {
            additionalBodyProperties["requireManualFraudApproval"] = JsonValue.from(value)
        }

        fun autoBlockFraud(value: Boolean) = apply {
            additionalBodyProperties["autoBlockFraud"] = JsonValue.from(value)
        }

        fun requireParticipantAuth(value: Boolean) = apply {
            additionalBodyProperties["requireParticipantAuth"] = JsonValue.from(value)
        }

        fun enforceGdprCompliance(value: Boolean) = apply {
            additionalBodyProperties["enforceGdprCompliance"] = JsonValue.from(value)
        }

        fun blockPaidAdsTraffic(value: Boolean) = apply {
            additionalBodyProperties["blockPaidAdsTraffic"] = JsonValue.from(value)
        }

        fun attributionModel(value: CampaignOptionsAttributionModel) = apply {
            additionalBodyProperties["attributionModel"] = JsonValue.from(value)
        }

        fun referralCookieWindowDays(value: CampaignOptionsReferralCookieWindowDays) = apply {
            additionalBodyProperties["referralCookieWindowDays"] = JsonValue.from(value)
        }

        fun referralCreditWindowDays(value: CampaignOptionsReferralCreditWindowDays?) = apply {
            additionalBodyProperties["referralCreditWindowDays"] = JsonValue.from(value)
        }

        fun payoutThreshold(value: Long?) = apply {
            additionalBodyProperties["payoutThreshold"] = JsonValue.from(value)
        }

        fun compliance(value: CampaignOptionsCompliance) = apply {
            additionalBodyProperties["compliance"] = JsonValue.from(value)
        }

        fun fraud(value: CampaignOptionsFraud) = apply {
            additionalBodyProperties["fraud"] = JsonValue.from(value)
        }

        fun taxDocumentation(value: CampaignOptionsTaxDocumentation) = apply {
            additionalBodyProperties["taxDocumentation"] = JsonValue.from(value)
        }

        fun notificationEmails(value: CampaignOptionsNotificationEmails) = apply {
            additionalBodyProperties["notificationEmails"] = JsonValue.from(value)
        }

        /** The languages your program runs in, and whether the language picker shows flags. */
        fun languages(value: CampaignOptionsLanguages) = apply {
            additionalBodyProperties["languages"] = JsonValue.from(value)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            this.additionalBodyProperties.clear()
            putAllAdditionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            additionalBodyProperties.put(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                this.additionalBodyProperties.putAll(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            additionalBodyProperties.remove(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalBodyProperty)
        }

        /**
         * Returns an immutable instance of [OptionUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): OptionUpdateParams =
            OptionUpdateParams(
                id,
                additionalHeaders.build(),
                additionalQueryParams.build(),
                additionalBodyProperties.toImmutable(),
            )
    }

    fun _body(): Map<String, JsonValue> = additionalBodyProperties

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OptionUpdateParams &&
            id == other.id &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams &&
            additionalBodyProperties == other.additionalBodyProperties
    }

    override fun hashCode(): Int =
        Objects.hash(id, additionalHeaders, additionalQueryParams, additionalBodyProperties)

    override fun toString() =
        "OptionUpdateParams{id=$id, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams, additionalBodyProperties=$additionalBodyProperties}"
}
