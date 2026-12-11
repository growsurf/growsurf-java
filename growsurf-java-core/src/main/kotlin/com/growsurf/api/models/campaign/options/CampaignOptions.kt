// File generated from our OpenAPI spec by Stainless.

package com.growsurf.api.models.campaign.options

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonAutoDetect
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.annotation.JsonValue as JsonValueAnnotation
import com.growsurf.api.core.ExcludeMissing
import com.growsurf.api.core.JsonField
import com.growsurf.api.core.JsonMissing
import com.growsurf.api.core.JsonObject
import com.growsurf.api.core.JsonValue
import com.growsurf.api.core.toImmutable
import com.growsurf.api.errors.GrowsurfInvalidDataException
import com.growsurf.api.models.campaign.Language
import com.growsurf.api.models.campaign.configField
import com.growsurf.api.models.campaign.putConfigField
import java.util.Objects
import java.util.Optional

enum class CampaignOptionsAffiliateApplicationMode(@get:JsonValueAnnotation val value: String) {
    OPEN_ENROLLMENT("OPEN_ENROLLMENT"),
    MANUAL_REVIEW("MANUAL_REVIEW"),
    AUTO_APPROVE("AUTO_APPROVE"),
}

enum class CampaignOptionsAffiliateReapplicationPolicy(@get:JsonValueAnnotation val value: String) {
    AFTER_COOLDOWN("AFTER_COOLDOWN"),
    DISABLED("DISABLED"),
}

enum class CampaignOptionsAttributionModel(@get:JsonValueAnnotation val value: String) {
    LAST_CLICK("LAST_CLICK"),
    FIRST_CLICK("FIRST_CLICK"),
}

enum class CampaignOptionsReferralCookieWindowDays(@get:JsonValueAnnotation val value: Long) {
    DAYS_1(1),
    DAYS_3(3),
    DAYS_7(7),
    DAYS_14(14),
    DAYS_30(30),
    DAYS_60(60),
    DAYS_90(90),
    DAYS_180(180),
    DAYS_365(365),
    DAYS_400(400),
}

enum class CampaignOptionsReferralCreditWindowDays(@get:JsonValueAnnotation val value: Long) {
    DAYS_1(1),
    DAYS_3(3),
    DAYS_7(7),
    DAYS_14(14),
    DAYS_30(30),
    DAYS_60(60),
    DAYS_90(90),
    DAYS_180(180),
    DAYS_365(365),
}

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsRecaptcha
constructor(
    @JsonProperty("isEnabled") private val isEnabled: Boolean? = null,
    @JsonProperty("siteKey")
    @ExcludeMissing
    private val siteKey: JsonField<String> = JsonMissing.of(),
    @JsonProperty("secretKey")
    @ExcludeMissing
    private val secretKey: JsonField<String> = JsonMissing.of(),
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    // Validate known values without conflating an omitted field with an explicit clear.
    init {
        siteKey.getOptional("siteKey")
        secretKey.getOptional("secretKey")
    }

    @JsonCreator
    constructor(
        @JsonProperty("isEnabled") isEnabled: Boolean? = null,
        @JsonProperty("siteKey") @ExcludeMissing siteKey: JsonField<String> = JsonMissing.of(),
        @JsonProperty("secretKey") @ExcludeMissing secretKey: JsonField<String> = JsonMissing.of(),
    ) : this(isEnabled, siteKey, secretKey, mutableMapOf())

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    fun isEnabled(): Optional<Boolean> = Optional.ofNullable(isEnabled)

    fun siteKey(): Optional<String> = siteKey.getOptional("siteKey")

    /** Write-only. The API never returns this value. */
    fun secretKey(): Optional<String> = secretKey.getOptional("secretKey")
}

/** US state restrictions for the program. */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsCompliance
constructor(
    @JsonProperty("blockedUsStates") private val blockedUsStates: List<String>? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    @JsonCreator
    constructor(
        @JsonProperty("blockedUsStates") blockedUsStates: List<String>? = null
    ) : this(blockedUsStates, mutableMapOf())

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    /**
     * US states the program is not available in, as two-letter codes such as `FL`. Only the 50
     * states are accepted (no DC or territories). Codes are case-insensitive and stored in
     * uppercase; an unknown code is rejected with `400`. Replaces the whole list. Send an empty
     * array to make the program available in every state. A signup from a listed state is refused
     * with `STATE_RESTRICTED`. The Terms and FAQ get a plain line naming these states; the API
     * updates that line when the list changes, and leaves a line you have edited.
     */
    fun blockedUsStates(): Optional<List<String>> = Optional.ofNullable(blockedUsStates)
}

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsFraud
constructor(
    @JsonProperty("blockedEmails") private val blockedEmails: List<String>? = null,
    @JsonProperty("blockedIps") private val blockedIps: List<String>? = null,
    @JsonProperty("blockedCountries") private val blockedCountries: List<String>? = null,
    @JsonProperty("allowedEmails") private val allowedEmails: List<String>? = null,
    @JsonProperty("allowedIps") private val allowedIps: List<String>? = null,
    @JsonProperty("allowedCountries") private val allowedCountries: List<String>? = null,
    @JsonProperty("blockBurnerEmails") private val blockBurnerEmails: Boolean? = null,
    @JsonProperty("blockDataCenterIps") private val blockDataCenterIps: Boolean? = null,
    @JsonProperty("blockHighRiskReferrers") private val blockHighRiskReferrers: Boolean? = null,
    @JsonProperty("autoBlockHighRiskIps") private val autoBlockHighRiskIps: Boolean? = null,
    @JsonProperty("maxSignupsPerIp2Min") private val maxSignupsPerIp2Min: Long? = null,
    @JsonProperty("maxSignupsPerIp10Min") private val maxSignupsPerIp10Min: Long? = null,
    @JsonProperty("recaptcha") private val recaptcha: CampaignOptionsRecaptcha? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    @JsonCreator
    constructor(
        @JsonProperty("blockedEmails") blockedEmails: List<String>? = null,
        @JsonProperty("blockedIps") blockedIps: List<String>? = null,
        @JsonProperty("blockedCountries") blockedCountries: List<String>? = null,
        @JsonProperty("allowedEmails") allowedEmails: List<String>? = null,
        @JsonProperty("allowedIps") allowedIps: List<String>? = null,
        @JsonProperty("allowedCountries") allowedCountries: List<String>? = null,
        @JsonProperty("blockBurnerEmails") blockBurnerEmails: Boolean? = null,
        @JsonProperty("blockDataCenterIps") blockDataCenterIps: Boolean? = null,
        @JsonProperty("blockHighRiskReferrers") blockHighRiskReferrers: Boolean? = null,
        @JsonProperty("autoBlockHighRiskIps") autoBlockHighRiskIps: Boolean? = null,
        @JsonProperty("maxSignupsPerIp2Min") maxSignupsPerIp2Min: Long? = null,
        @JsonProperty("maxSignupsPerIp10Min") maxSignupsPerIp10Min: Long? = null,
        @JsonProperty("recaptcha") recaptcha: CampaignOptionsRecaptcha? = null,
    ) : this(
        blockedEmails,
        blockedIps,
        blockedCountries,
        allowedEmails,
        allowedIps,
        allowedCountries,
        blockBurnerEmails,
        blockDataCenterIps,
        blockHighRiskReferrers,
        autoBlockHighRiskIps,
        maxSignupsPerIp2Min,
        maxSignupsPerIp10Min,
        recaptcha,
        mutableMapOf(),
    )

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    /**
     * Blocked emails. Each new entry must be an email address or an email pattern with `*`
     * wildcards, such as `*@hooli.com`. Max 10000. Replaces the whole list.
     */
    fun blockedEmails(): Optional<List<String>> = Optional.ofNullable(blockedEmails)

    /**
     * Blocked IP addresses. Each new entry must be an IPv4 or IPv6 address or a pattern with `*`
     * wildcards, such as `203.0.113.*`. Max 10000. Replaces the whole list.
     */
    fun blockedIps(): Optional<List<String>> = Optional.ofNullable(blockedIps)

    fun blockedCountries(): Optional<List<String>> = Optional.ofNullable(blockedCountries)

    /**
     * Allowed email addresses or patterns. Each new entry must be an email address or an email
     * pattern with `*` wildcards. Replaces the whole list.
     */
    fun allowedEmails(): Optional<List<String>> = Optional.ofNullable(allowedEmails)

    /**
     * Allowed IP addresses or patterns. Each new entry must be an IPv4 or IPv6 address or a pattern
     * with `*` wildcards. Replaces the whole list.
     */
    fun allowedIps(): Optional<List<String>> = Optional.ofNullable(allowedIps)

    fun allowedCountries(): Optional<List<String>> = Optional.ofNullable(allowedCountries)

    fun blockBurnerEmails(): Optional<Boolean> = Optional.ofNullable(blockBurnerEmails)

    fun blockDataCenterIps(): Optional<Boolean> = Optional.ofNullable(blockDataCenterIps)

    fun blockHighRiskReferrers(): Optional<Boolean> = Optional.ofNullable(blockHighRiskReferrers)

    fun autoBlockHighRiskIps(): Optional<Boolean> = Optional.ofNullable(autoBlockHighRiskIps)

    fun maxSignupsPerIp2Min(): Optional<Long> = Optional.ofNullable(maxSignupsPerIp2Min)

    fun maxSignupsPerIp10Min(): Optional<Long> = Optional.ofNullable(maxSignupsPerIp10Min)

    fun recaptcha(): Optional<CampaignOptionsRecaptcha> = Optional.ofNullable(recaptcha)
}

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsTaxDocumentation
constructor(
    @JsonProperty("companyName")
    @ExcludeMissing
    private val companyName: JsonField<String> = JsonMissing.of(),
    @JsonProperty("vatNumber")
    @ExcludeMissing
    private val vatNumber: JsonField<String> = JsonMissing.of(),
    @JsonProperty("addressLine1")
    @ExcludeMissing
    private val addressLine1: JsonField<String> = JsonMissing.of(),
    @JsonProperty("addressLine2")
    @ExcludeMissing
    private val addressLine2: JsonField<String> = JsonMissing.of(),
    @JsonProperty("city") @ExcludeMissing private val city: JsonField<String> = JsonMissing.of(),
    @JsonProperty("state") @ExcludeMissing private val state: JsonField<String> = JsonMissing.of(),
    @JsonProperty("postalCode")
    @ExcludeMissing
    private val postalCode: JsonField<String> = JsonMissing.of(),
    @JsonProperty("country")
    @ExcludeMissing
    private val country: JsonField<String> = JsonMissing.of(),
    @JsonProperty("collectAffiliateVat") private val collectAffiliateVat: Boolean? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    // Validate known values without conflating an omitted field with an explicit clear.
    init {
        companyName.getOptional("companyName")
        vatNumber.getOptional("vatNumber")
        addressLine1.getOptional("addressLine1")
        addressLine2.getOptional("addressLine2")
        city.getOptional("city")
        state.getOptional("state")
        postalCode.getOptional("postalCode")
        country.getOptional("country")
    }

    @JsonCreator
    constructor(
        @JsonProperty("companyName")
        @ExcludeMissing
        companyName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vatNumber") @ExcludeMissing vatNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("addressLine1")
        @ExcludeMissing
        addressLine1: JsonField<String> = JsonMissing.of(),
        @JsonProperty("addressLine2")
        @ExcludeMissing
        addressLine2: JsonField<String> = JsonMissing.of(),
        @JsonProperty("city") @ExcludeMissing city: JsonField<String> = JsonMissing.of(),
        @JsonProperty("state") @ExcludeMissing state: JsonField<String> = JsonMissing.of(),
        @JsonProperty("postalCode")
        @ExcludeMissing
        postalCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("country") @ExcludeMissing country: JsonField<String> = JsonMissing.of(),
        @JsonProperty("collectAffiliateVat") collectAffiliateVat: Boolean? = null,
    ) : this(
        companyName,
        vatNumber,
        addressLine1,
        addressLine2,
        city,
        state,
        postalCode,
        country,
        collectAffiliateVat,
        mutableMapOf(),
    )

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    fun companyName(): Optional<String> = companyName.getOptional("companyName")

    fun vatNumber(): Optional<String> = vatNumber.getOptional("vatNumber")

    fun addressLine1(): Optional<String> = addressLine1.getOptional("addressLine1")

    fun addressLine2(): Optional<String> = addressLine2.getOptional("addressLine2")

    fun city(): Optional<String> = city.getOptional("city")

    fun state(): Optional<String> = state.getOptional("state")

    fun postalCode(): Optional<String> = postalCode.getOptional("postalCode")

    fun country(): Optional<String> = country.getOptional("country")

    fun collectAffiliateVat(): Optional<Boolean> = Optional.ofNullable(collectAffiliateVat)
}

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsNotificationEvents
constructor(
    @JsonProperty("PARTICIPANT_REACHED_A_GOAL")
    private val participantReachedAGoal: Boolean? = null,
    @JsonProperty("NEW_PARTICIPANT_ADDED_NON_REFERRED")
    private val newParticipantAddedNonReferred: Boolean? = null,
    @JsonProperty("NEW_PARTICIPANT_ADDED_REFERRED")
    private val newParticipantAddedReferred: Boolean? = null,
    @JsonProperty("CAMPAIGN_ENDED") private val campaignEnded: Boolean? = null,
    @JsonProperty("WEEKLY_PERFORMANCE_REPORT") private val weeklyPerformanceReport: Boolean? = null,
    @JsonProperty("MONTHLY_PERFORMANCE_REPORT")
    private val monthlyPerformanceReport: Boolean? = null,
    @JsonProperty("NEW_COMMISSION_ADDED") private val newCommissionAdded: Boolean? = null,
    @JsonProperty("COMMISSION_ADJUSTED") private val commissionAdjusted: Boolean? = null,
    @JsonProperty("NEW_PAYOUT_ISSUED") private val newPayoutIssued: Boolean? = null,
    @JsonProperty("AFFILIATE_BATCH_PAYOUT_COMPLETED")
    private val affiliateBatchPayoutCompleted: Boolean? = null,
    @JsonProperty("MONTHLY_PAYOUT_REMINDER") private val monthlyPayoutReminder: Boolean? = null,
    @JsonProperty("AFFILIATE_APPLICATIONS_PENDING_REVIEW")
    private val affiliateApplicationsPendingReview: Boolean? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    @JsonCreator
    constructor(
        @JsonProperty("PARTICIPANT_REACHED_A_GOAL") participantReachedAGoal: Boolean? = null,
        @JsonProperty("NEW_PARTICIPANT_ADDED_NON_REFERRED")
        newParticipantAddedNonReferred: Boolean? = null,
        @JsonProperty("NEW_PARTICIPANT_ADDED_REFERRED")
        newParticipantAddedReferred: Boolean? = null,
        @JsonProperty("CAMPAIGN_ENDED") campaignEnded: Boolean? = null,
        @JsonProperty("WEEKLY_PERFORMANCE_REPORT") weeklyPerformanceReport: Boolean? = null,
        @JsonProperty("MONTHLY_PERFORMANCE_REPORT") monthlyPerformanceReport: Boolean? = null,
        @JsonProperty("NEW_COMMISSION_ADDED") newCommissionAdded: Boolean? = null,
        @JsonProperty("COMMISSION_ADJUSTED") commissionAdjusted: Boolean? = null,
        @JsonProperty("NEW_PAYOUT_ISSUED") newPayoutIssued: Boolean? = null,
        @JsonProperty("AFFILIATE_BATCH_PAYOUT_COMPLETED")
        affiliateBatchPayoutCompleted: Boolean? = null,
        @JsonProperty("MONTHLY_PAYOUT_REMINDER") monthlyPayoutReminder: Boolean? = null,
        @JsonProperty("AFFILIATE_APPLICATIONS_PENDING_REVIEW")
        affiliateApplicationsPendingReview: Boolean? = null,
    ) : this(
        participantReachedAGoal,
        newParticipantAddedNonReferred,
        newParticipantAddedReferred,
        campaignEnded,
        weeklyPerformanceReport,
        monthlyPerformanceReport,
        newCommissionAdded,
        commissionAdjusted,
        newPayoutIssued,
        affiliateBatchPayoutCompleted,
        monthlyPayoutReminder,
        affiliateApplicationsPendingReview,
        mutableMapOf(),
    )

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    fun participantReachedAGoal(): Optional<Boolean> = Optional.ofNullable(participantReachedAGoal)

    fun newParticipantAddedNonReferred(): Optional<Boolean> =
        Optional.ofNullable(newParticipantAddedNonReferred)

    fun newParticipantAddedReferred(): Optional<Boolean> =
        Optional.ofNullable(newParticipantAddedReferred)

    fun campaignEnded(): Optional<Boolean> = Optional.ofNullable(campaignEnded)

    fun weeklyPerformanceReport(): Optional<Boolean> = Optional.ofNullable(weeklyPerformanceReport)

    fun monthlyPerformanceReport(): Optional<Boolean> =
        Optional.ofNullable(monthlyPerformanceReport)

    /**
     * Referral programs only. Send recipients an email on the first of each month when manual
     * rewards are unsent or need approval. No email is sent when there is nothing to do.
     */
    fun monthlyRewardReminder(): Optional<Boolean> =
        additionalProperties["MONTHLY_REWARD_REMINDER"]?.asBoolean() ?: Optional.empty()

    /**
     * Referral programs only. Send recipients an email each Monday when manual rewards are unsent
     * or need approval. No email is sent when there is nothing to do.
     */
    fun weeklyRewardReminder(): Optional<Boolean> =
        additionalProperties["WEEKLY_REWARD_REMINDER"]?.asBoolean() ?: Optional.empty()

    fun newCommissionAdded(): Optional<Boolean> = Optional.ofNullable(newCommissionAdded)

    fun commissionAdjusted(): Optional<Boolean> = Optional.ofNullable(commissionAdjusted)

    fun newPayoutIssued(): Optional<Boolean> = Optional.ofNullable(newPayoutIssued)

    fun affiliateBatchPayoutCompleted(): Optional<Boolean> =
        Optional.ofNullable(affiliateBatchPayoutCompleted)

    fun monthlyPayoutReminder(): Optional<Boolean> = Optional.ofNullable(monthlyPayoutReminder)

    fun affiliateApplicationsPendingReview(): Optional<Boolean> =
        Optional.ofNullable(affiliateApplicationsPendingReview)
}

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsNotificationEmails
constructor(
    @JsonProperty("recipients") private val recipients: List<String>? = null,
    @JsonProperty("events") private val events: CampaignOptionsNotificationEvents? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    @JsonCreator
    constructor(
        @JsonProperty("recipients") recipients: List<String>? = null,
        @JsonProperty("events") events: CampaignOptionsNotificationEvents? = null,
    ) : this(recipients, events, mutableMapOf())

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    /**
     * Email addresses that receive program notifications. Send at least one valid address. Joined
     * with `, `, the list can have up to 500 characters. A value that is already saved is accepted
     * unchanged, even when it breaks a newer limit.
     */
    fun recipients(): Optional<List<String>> = Optional.ofNullable(recipients)

    fun events(): Optional<CampaignOptionsNotificationEvents> = Optional.ofNullable(events)
}

/**
 * The languages your program runs in (Options > Languages in the dashboard). Participants see the
 * program in their language, and their emails follow it.
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
data class CampaignOptionsLanguages
constructor(
    @JsonProperty("baseLanguage") private val baseLanguage: Language? = null,
    @JsonProperty("additionalLanguages") private val additionalLanguages: List<Language>? = null,
    @field:JsonAnySetter
    private val additionalProperties: MutableMap<String, JsonValue> = mutableMapOf(),
) {
    @JsonCreator
    constructor(
        @JsonProperty("baseLanguage") baseLanguage: Language? = null,
        @JsonProperty("additionalLanguages") additionalLanguages: List<Language>? = null,
    ) : this(baseLanguage, additionalLanguages, mutableMapOf())

    // Keep new fields in the existing map so published constructor and copy JVM signatures remain
    // valid.
    constructor(
        showFlags: Boolean,
        baseLanguage: Language? = null,
        additionalLanguages: List<Language>? = null,
    ) : this(
        baseLanguage,
        additionalLanguages,
        mutableMapOf("showFlags" to JsonValue.from(showFlags)),
    )

    /**
     * Sets [flagCountries] (language code to flag country). A `null` value goes back to that
     * language's default flag; languages left out keep their current flag.
     */
    constructor(
        flagCountries: Map<String, String?>,
        showFlags: Boolean? = null,
        baseLanguage: Language? = null,
        additionalLanguages: List<Language>? = null,
    ) : this(
        baseLanguage,
        additionalLanguages,
        listOfNotNull(
                "flagCountries" to
                    JsonObject.of(flagCountries.mapValues { JsonValue.from(it.value) }),
                showFlags?.let { "showFlags" to JsonValue.from(it) },
            )
            .toMap(mutableMapOf()),
    )

    /** Returns additional fields supplied by the API. */
    @JsonAnyGetter
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties.toImmutable()

    /**
     * The language you write the program in. Participants see it when their language isn't one of
     * the program's languages, and for any text you haven't translated. Defaults to `en`.
     */
    fun baseLanguage(): Optional<Language> = Optional.ofNullable(baseLanguage)

    /**
     * Other languages participants can see, besides `baseLanguage`. Send the full list; send an
     * empty list to turn them all off. Translations are managed in the dashboard and are kept when
     * you remove a language.
     */
    fun additionalLanguages(): Optional<List<Language>> = Optional.ofNullable(additionalLanguages)

    /**
     * Shows a flag next to each language name in the language picker participants use. New programs
     * start with `false`.
     */
    fun showFlags(): Optional<Boolean> =
        additionalProperties["showFlags"]?.asBoolean() ?: Optional.empty()

    /**
     * The flag shown next to each language name when `showFlags` is on, keyed by language code (for
     * example `en` to `GB`). Only languages with more than one flag to choose from are listed.
     * Values are ISO 3166 country codes; `ES-CT` is Catalonia. Send `null` for a language to go
     * back to its default flag.
     */
    fun flagCountries(): Optional<Map<String, String>> =
        additionalProperties["flagCountries"]?.asObject()?.map { countries ->
            countries
                .mapNotNull { (code, country) ->
                    country.asString().orElse(null)?.let { code to it }
                }
                .toMap()
        } ?: Optional.empty()

    /**
     * Read-only. When `baseLanguage` is not `en`, how much of the program's text in the Program
     * Editor is not in the base language yet. GrowSurf translates its own default text for you.
     * Text you wrote stays as you wrote it until you translate it from Options > Languages in the
     * dashboard. Empty when `baseLanguage` is `en`, or when your account does not include
     * additional languages. It is ignored in updates.
     */
    fun baseLanguageTranslation(): Optional<CampaignOptionsBaseLanguageTranslation> =
        additionalProperties["baseLanguageTranslation"]?.asObject()?.flatMap { counts ->
            val untranslated = counts["untranslated"]?.asNumber()?.orElse(null)
            val total = counts["total"]?.asNumber()?.orElse(null)
            if (untranslated == null || total == null) {
                Optional.empty()
            } else {
                Optional.of(
                    CampaignOptionsBaseLanguageTranslation(untranslated.toLong(), total.toLong())
                )
            }
        } ?: Optional.empty()

    /**
     * Validates that every language is one this SDK version knows.
     *
     * @throws GrowsurfInvalidDataException if a language code is unknown.
     */
    fun validate(): CampaignOptionsLanguages = apply {
        baseLanguage?.validate()
        additionalLanguages?.forEach { it.validate() }
    }
}

/** How much of the program's text in the Program Editor is not in the base language yet. */
data class CampaignOptionsBaseLanguageTranslation(
    private val untranslated: Long,
    private val total: Long,
) {
    /**
     * How many texts have no current translation in the base language. This includes default text
     * GrowSurf is still translating, so it can stay high for a few minutes after you change
     * `baseLanguage`.
     */
    fun untranslated(): Long = untranslated

    /** How many texts the Program Editor holds for this program. */
    fun total(): Long = total
}

/**
 * Program Editor **Options** tab configuration. Documented fields are typed. The contract remains
 * open to future options, which are available through [_additionalProperties].
 */
class CampaignOptions
@JsonCreator
private constructor(
    @com.fasterxml.jackson.annotation.JsonValue
    private val additionalProperties: Map<String, JsonValue>
) {

    fun affiliateApplicationMode(): Optional<CampaignOptionsAffiliateApplicationMode> =
        configField(additionalProperties, "affiliateApplicationMode")

    fun affiliateReapplicationPolicy(): Optional<CampaignOptionsAffiliateReapplicationPolicy> =
        configField(additionalProperties, "affiliateReapplicationPolicy")

    fun affiliateReapplicationCooldownDays(): Optional<Long> =
        configField(additionalProperties, "affiliateReapplicationCooldownDays")

    fun affiliateApplicationReviewEstimateBusinessDays(): Optional<Long> =
        configField(additionalProperties, "affiliateApplicationReviewEstimateBusinessDays")

    fun requireManualRewardApproval(): Optional<Boolean> =
        configField(additionalProperties, "requireManualRewardApproval")

    fun autoFulfillRewards(): Optional<Boolean> =
        configField(additionalProperties, "autoFulfillRewards")

    fun requireManualFraudApproval(): Optional<Boolean> =
        configField(additionalProperties, "requireManualFraudApproval")

    fun autoBlockFraud(): Optional<Boolean> = configField(additionalProperties, "autoBlockFraud")

    fun requireParticipantAuth(): Optional<Boolean> =
        configField(additionalProperties, "requireParticipantAuth")

    fun enforceGdprCompliance(): Optional<Boolean> =
        configField(additionalProperties, "enforceGdprCompliance")

    fun blockPaidAdsTraffic(): Optional<Boolean> =
        configField(additionalProperties, "blockPaidAdsTraffic")

    fun attributionModel(): Optional<CampaignOptionsAttributionModel> =
        configField(additionalProperties, "attributionModel")

    fun referralCookieWindowDays(): Optional<CampaignOptionsReferralCookieWindowDays> =
        configField(additionalProperties, "referralCookieWindowDays")

    fun referralCreditWindowDays(): Optional<CampaignOptionsReferralCreditWindowDays> =
        configField(additionalProperties, "referralCreditWindowDays")

    fun payoutThreshold(): Optional<Long> = configField(additionalProperties, "payoutThreshold")

    /** US state restrictions. The states the program is not available in. */
    fun compliance(): Optional<CampaignOptionsCompliance> =
        configField(additionalProperties, "compliance")

    fun fraud(): Optional<CampaignOptionsFraud> = configField(additionalProperties, "fraud")

    fun taxDocumentation(): Optional<CampaignOptionsTaxDocumentation> =
        configField(additionalProperties, "taxDocumentation")

    fun notificationEmails(): Optional<CampaignOptionsNotificationEmails> =
        configField(additionalProperties, "notificationEmails")

    /** The languages your program runs in, and whether the language picker shows flags. */
    fun languages(): Optional<CampaignOptionsLanguages> =
        configField(additionalProperties, "languages")

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [CampaignOptions]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignOptions]. */
    class Builder internal constructor() {

        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(options: CampaignOptions) = apply {
            additionalProperties = options.additionalProperties.toMutableMap()
        }

        fun affiliateApplicationMode(value: CampaignOptionsAffiliateApplicationMode) = apply {
            additionalProperties.putConfigField("affiliateApplicationMode", value)
        }

        fun affiliateReapplicationPolicy(value: CampaignOptionsAffiliateReapplicationPolicy) =
            apply {
                additionalProperties.putConfigField("affiliateReapplicationPolicy", value)
            }

        fun affiliateReapplicationCooldownDays(value: Long) = apply {
            additionalProperties.putConfigField("affiliateReapplicationCooldownDays", value)
        }

        fun affiliateApplicationReviewEstimateBusinessDays(value: Long?) = apply {
            additionalProperties.putConfigField(
                "affiliateApplicationReviewEstimateBusinessDays",
                value,
            )
        }

        fun requireManualRewardApproval(value: Boolean) = apply {
            additionalProperties.putConfigField("requireManualRewardApproval", value)
        }

        fun autoFulfillRewards(value: Boolean) = apply {
            additionalProperties.putConfigField("autoFulfillRewards", value)
        }

        fun requireManualFraudApproval(value: Boolean) = apply {
            additionalProperties.putConfigField("requireManualFraudApproval", value)
        }

        fun autoBlockFraud(value: Boolean) = apply {
            additionalProperties.putConfigField("autoBlockFraud", value)
        }

        fun requireParticipantAuth(value: Boolean) = apply {
            additionalProperties.putConfigField("requireParticipantAuth", value)
        }

        fun enforceGdprCompliance(value: Boolean) = apply {
            additionalProperties.putConfigField("enforceGdprCompliance", value)
        }

        fun blockPaidAdsTraffic(value: Boolean) = apply {
            additionalProperties.putConfigField("blockPaidAdsTraffic", value)
        }

        fun attributionModel(value: CampaignOptionsAttributionModel) = apply {
            additionalProperties.putConfigField("attributionModel", value)
        }

        fun referralCookieWindowDays(value: CampaignOptionsReferralCookieWindowDays) = apply {
            additionalProperties.putConfigField("referralCookieWindowDays", value)
        }

        fun referralCreditWindowDays(value: CampaignOptionsReferralCreditWindowDays?) = apply {
            additionalProperties.putConfigField("referralCreditWindowDays", value)
        }

        fun payoutThreshold(value: Long?) = apply {
            additionalProperties.putConfigField("payoutThreshold", value)
        }

        fun compliance(value: CampaignOptionsCompliance) = apply {
            additionalProperties.putConfigField("compliance", value)
        }

        fun fraud(value: CampaignOptionsFraud) = apply {
            additionalProperties.putConfigField("fraud", value)
        }

        fun taxDocumentation(value: CampaignOptionsTaxDocumentation) = apply {
            additionalProperties.putConfigField("taxDocumentation", value)
        }

        fun notificationEmails(value: CampaignOptionsNotificationEmails) = apply {
            additionalProperties.putConfigField("notificationEmails", value)
        }

        fun languages(value: CampaignOptionsLanguages) = apply {
            additionalProperties.putConfigField("languages", value)
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [CampaignOptions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CampaignOptions = CampaignOptions(additionalProperties.toImmutable())
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws GrowsurfInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): CampaignOptions = apply {
        if (validated) {
            return@apply
        }

        affiliateApplicationMode().orElse(null)
        affiliateReapplicationPolicy().orElse(null)
        affiliateReapplicationCooldownDays().orElse(null)
        affiliateApplicationReviewEstimateBusinessDays().orElse(null)
        requireManualRewardApproval().orElse(null)
        autoFulfillRewards().orElse(null)
        requireManualFraudApproval().orElse(null)
        autoBlockFraud().orElse(null)
        requireParticipantAuth().orElse(null)
        enforceGdprCompliance().orElse(null)
        blockPaidAdsTraffic().orElse(null)
        attributionModel().orElse(null)
        referralCookieWindowDays().orElse(null)
        referralCreditWindowDays().orElse(null)
        payoutThreshold().orElse(null)
        compliance().orElse(null)
        fraud().orElse(null)
        taxDocumentation().orElse(null)
        notificationEmails().orElse(null)
        languages().ifPresent { it.validate() }
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: GrowsurfInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignOptions && additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "CampaignOptions{additionalProperties=$additionalProperties}"
}
