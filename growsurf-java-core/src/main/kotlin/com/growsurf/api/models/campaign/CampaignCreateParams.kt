// File generated from our OpenAPI spec by Stainless.

package com.growsurf.api.models.campaign

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.growsurf.api.core.Enum
import com.growsurf.api.core.ExcludeMissing
import com.growsurf.api.core.JsonField
import com.growsurf.api.core.JsonMissing
import com.growsurf.api.core.JsonValue
import com.growsurf.api.core.Params
import com.growsurf.api.core.checkKnown
import com.growsurf.api.core.checkRequired
import com.growsurf.api.core.http.Headers
import com.growsurf.api.core.http.QueryParams
import com.growsurf.api.core.toImmutable
import com.growsurf.api.errors.GrowsurfInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a new program pre-populated with type-appropriate defaults, plus any optional inline
 * rewards. The new program is created in `DRAFT` status and owned by the API key's bound team.
 * Requires the team owner's verified email.
 */
class CampaignCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The program type. Immutable after creation.
     *
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = body.type()

    /**
     * The program name. Defaults to a generated friendly label plus the creation date.
     *
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun companyName(): Optional<String> = body.companyName()

    /**
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun companyLogoImageUrl(): Optional<String> = body.companyLogoImageUrl()

    /**
     * ISO 4217 currency code. Defaults to USD. Chosen when the program is created and immutable
     * afterward — it cannot be changed on update.
     *
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun currencyIso(): Optional<String> = body.currencyIso()

    /**
     * What the program is for, which seeds the share buttons and the starter rewards that suit that
     * audience. Set it when you create the program; it is not accepted on update.
     *
     * Programs whose participants refer other businesses (`CUSTOMERS`, `USERS`,
     * `B2B_SAAS_SELF_SERVICE`, `B2B_SAAS_ENTERPRISE`, `HEALTHCARE_PROVIDERS`) start with the
     * LinkedIn share button visible. Consumer, financial, education, insurance, telehealth,
     * newsletter, and waitlist programs (`B2C_SUBSCRIPTIONS`, `FINANCIAL_SERVICES`,
     * `ONLINE_EDUCATION`, `INSURANCE`, `ONLINE_INSURANCE`, `TELEHEALTH`, `SUBSCRIBERS`, `WAITLIST`)
     * start with it hidden. On a referral program, each goal also sets the rest of its share
     * buttons to suit that audience — a telehealth program keeps the public feeds off, a consumer
     * subscription turns Pinterest and Reddit on. An affiliate program has its own share defaults,
     * so only the LinkedIn default above applies to one. Omit `goal` and every share button keeps
     * its standard default. Change any of it afterward with `PATCH /campaign/{id}/design`.
     *
     * When you create a referral program without `rewards`, the goal also decides the starter
     * rewards: most goals get one double-sided reward, `HEALTHCARE_PROVIDERS` gets a single-sided
     * reward, `SUBSCRIBERS` gets a four-step milestone ladder, and `WAITLIST` gets a leaderboard.
     * Every starter reward arrives switched off with a placeholder name, so the program awards
     * nothing until you set the amount and turn one on.
     *
     * `TELEHEALTH` is for consumer telehealth and wellness subscriptions, where patients refer
     * friends. `HEALTHCARE_PROVIDERS` is for provider networks and clinician-facing products, where
     * practices refer peer practices. A `TELEHEALTH` program also starts with
     * `useGrowSurfHostedLinks` on, so each referral link is a GrowSurf-hosted link; turn it off
     * with `PATCH /campaign/{id}/installation`. It also starts with `offerPageRedirectSeconds` set
     * to `10` and with starter offer-page content (`referredExperience.offerPageDescription` and
     * `offerPageSteps`). Values you send in the create request are kept. `INSURANCE` replaces
     * `ONLINE_INSURANCE`, which is still accepted and behaves identically.
     *
     * New `TELEHEALTH` referral programs hide referrer names and photos in friend-facing elements
     * and hide the individual Referral Status list and leaderboard. Email reveal is off, full email
     * masking is on, and signup and conversion alerts to referrers start off. Reward emails stay
     * available. If a visible reward pays the referrer, the default share messages and email
     * subject also say the participant may earn a reward. Change these settings afterward through
     * the Design and Emails endpoints; existing and cloned programs keep their saved settings.
     *
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun goal(): Optional<Goal> = body.goal()

    /**
     * Optional inline rewards to create with the program.
     *
     * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rewards(): Optional<List<Reward>> = body.rewards()

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _type(): JsonField<Type> = body._type()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [companyName].
     *
     * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _companyName(): JsonField<String> = body._companyName()

    /**
     * Returns the raw JSON value of [companyLogoImageUrl].
     *
     * Unlike [companyLogoImageUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _companyLogoImageUrl(): JsonField<String> = body._companyLogoImageUrl()

    /**
     * Returns the raw JSON value of [currencyIso].
     *
     * Unlike [currencyIso], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _currencyIso(): JsonField<String> = body._currencyIso()

    /**
     * Returns the raw JSON value of [goal].
     *
     * Unlike [goal], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _goal(): JsonField<Goal> = body._goal()

    /**
     * Returns the raw JSON value of [rewards].
     *
     * Unlike [rewards], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _rewards(): JsonField<List<Reward>> = body._rewards()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CampaignCreateParams].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(campaignCreateParams: CampaignCreateParams) = apply {
            body = campaignCreateParams.body.toBuilder()
            additionalHeaders = campaignCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [type]
         * - [name]
         * - [companyName]
         * - [companyLogoImageUrl]
         * - [currencyIso]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The program type. Immutable after creation. */
        fun type(type: Type) = apply { body.type(type) }

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { body.type(type) }

        /** The program name. Defaults to a generated friendly label plus the creation date. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        fun companyName(companyName: String?) = apply { body.companyName(companyName) }

        /** Alias for calling [Builder.companyName] with `companyName.orElse(null)`. */
        fun companyName(companyName: Optional<String>) = companyName(companyName.getOrNull())

        /**
         * Sets [Builder.companyName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun companyName(companyName: JsonField<String>) = apply { body.companyName(companyName) }

        fun companyLogoImageUrl(companyLogoImageUrl: String?) = apply {
            body.companyLogoImageUrl(companyLogoImageUrl)
        }

        /**
         * Alias for calling [Builder.companyLogoImageUrl] with `companyLogoImageUrl.orElse(null)`.
         */
        fun companyLogoImageUrl(companyLogoImageUrl: Optional<String>) =
            companyLogoImageUrl(companyLogoImageUrl.getOrNull())

        /**
         * Sets [Builder.companyLogoImageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.companyLogoImageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun companyLogoImageUrl(companyLogoImageUrl: JsonField<String>) = apply {
            body.companyLogoImageUrl(companyLogoImageUrl)
        }

        /**
         * ISO 4217 currency code. Defaults to USD. Chosen when the program is created and immutable
         * afterward — it cannot be changed on update.
         */
        fun currencyIso(currencyIso: String) = apply { body.currencyIso(currencyIso) }

        /**
         * Sets [Builder.currencyIso] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currencyIso] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun currencyIso(currencyIso: JsonField<String>) = apply { body.currencyIso(currencyIso) }

        /**
         * What the program is for, which seeds the share buttons and the starter rewards that suit
         * that audience. Set it when you create the program; it is not accepted on update.
         *
         * Programs whose participants refer other businesses (`CUSTOMERS`, `USERS`,
         * `B2B_SAAS_SELF_SERVICE`, `B2B_SAAS_ENTERPRISE`, `HEALTHCARE_PROVIDERS`) start with the
         * LinkedIn share button visible. Consumer, financial, education, insurance, telehealth,
         * newsletter, and waitlist programs (`B2C_SUBSCRIPTIONS`, `FINANCIAL_SERVICES`,
         * `ONLINE_EDUCATION`, `INSURANCE`, `ONLINE_INSURANCE`, `TELEHEALTH`, `SUBSCRIBERS`,
         * `WAITLIST`) start with it hidden. On a referral program, each goal also sets the rest of
         * its share buttons to suit that audience — a telehealth program keeps the public feeds
         * off, a consumer subscription turns Pinterest and Reddit on. An affiliate program has its
         * own share defaults, so only the LinkedIn default above applies to one. Omit `goal` and
         * every share button keeps its standard default. Change any of it afterward with `PATCH
         * /campaign/{id}/design`.
         *
         * When you create a referral program without `rewards`, the goal also decides the starter
         * rewards: most goals get one double-sided reward, `HEALTHCARE_PROVIDERS` gets a
         * single-sided reward, `SUBSCRIBERS` gets a four-step milestone ladder, and `WAITLIST` gets
         * a leaderboard. Every starter reward arrives switched off with a placeholder name, so the
         * program awards nothing until you set the amount and turn one on.
         *
         * `TELEHEALTH` is for consumer telehealth and wellness subscriptions, where patients refer
         * friends. `HEALTHCARE_PROVIDERS` is for provider networks and clinician-facing products,
         * where practices refer peer practices. A `TELEHEALTH` program also starts with
         * `useGrowSurfHostedLinks` on, so each referral link is a GrowSurf-hosted link; turn it off
         * with `PATCH /campaign/{id}/installation`. It also starts with `offerPageRedirectSeconds`
         * set to `10` and with starter offer-page content
         * (`referredExperience.offerPageDescription` and `offerPageSteps`). Values you send in the
         * create request are kept. `INSURANCE` replaces `ONLINE_INSURANCE`, which is still accepted
         * and behaves identically.
         *
         * New `TELEHEALTH` referral programs hide referrer names and photos in friend-facing
         * elements and hide the individual Referral Status list and leaderboard. Email reveal is
         * off, full email masking is on, and signup and conversion alerts to referrers start off.
         * Reward emails stay available. If a visible reward pays the referrer, the default share
         * messages and email subject also say the participant may earn a reward. Change these
         * settings afterward through the Design and Emails endpoints; existing and cloned programs
         * keep their saved settings.
         */
        fun goal(goal: Goal) = apply { body.goal(goal) }

        /**
         * Sets [Builder.goal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.goal] with a well-typed [Goal] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun goal(goal: JsonField<Goal>) = apply { body.goal(goal) }

        /** Optional inline rewards to create with the program. */
        fun rewards(rewards: List<Reward>) = apply { body.rewards(rewards) }

        /**
         * Sets [Builder.rewards] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rewards] with a well-typed `List<Reward>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rewards(rewards: JsonField<List<Reward>>) = apply { body.rewards(rewards) }

        /**
         * Adds a single [Reward] to [rewards].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReward(reward: Reward) = apply { body.addReward(reward) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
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

        /**
         * Returns an immutable instance of [CampaignCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CampaignCreateParams =
            CampaignCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /**
     * Request body for creating a program. Only `type` is required; everything else is
     * server-defaulted.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val type: JsonField<Type>,
        private val name: JsonField<String>,
        private val companyName: JsonField<String>,
        private val companyLogoImageUrl: JsonField<String>,
        private val currencyIso: JsonField<String>,
        private val goal: JsonField<Goal>,
        private val rewards: JsonField<List<Reward>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("companyName")
            @ExcludeMissing
            companyName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("companyLogoImageUrl")
            @ExcludeMissing
            companyLogoImageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("currencyISO")
            @ExcludeMissing
            currencyIso: JsonField<String> = JsonMissing.of(),
            @JsonProperty("goal") @ExcludeMissing goal: JsonField<Goal> = JsonMissing.of(),
            @JsonProperty("rewards")
            @ExcludeMissing
            rewards: JsonField<List<Reward>> = JsonMissing.of(),
        ) : this(
            type,
            name,
            companyName,
            companyLogoImageUrl,
            currencyIso,
            goal,
            rewards,
            mutableMapOf(),
        )

        /**
         * The program type. Immutable after creation.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun type(): Type = type.getRequired("type")

        /**
         * The program name. Defaults to a generated friendly label plus the creation date.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun companyName(): Optional<String> = companyName.getOptional("companyName")

        /**
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun companyLogoImageUrl(): Optional<String> =
            companyLogoImageUrl.getOptional("companyLogoImageUrl")

        /**
         * ISO 4217 currency code. Defaults to USD. Chosen when the program is created and immutable
         * afterward — it cannot be changed on update.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun currencyIso(): Optional<String> = currencyIso.getOptional("currencyISO")

        /**
         * What the program is for, which seeds the share buttons and the starter rewards that suit
         * that audience. Set it when you create the program; it is not accepted on update.
         *
         * Programs whose participants refer other businesses (`CUSTOMERS`, `USERS`,
         * `B2B_SAAS_SELF_SERVICE`, `B2B_SAAS_ENTERPRISE`, `HEALTHCARE_PROVIDERS`) start with the
         * LinkedIn share button visible. Consumer, financial, education, insurance, telehealth,
         * newsletter, and waitlist programs (`B2C_SUBSCRIPTIONS`, `FINANCIAL_SERVICES`,
         * `ONLINE_EDUCATION`, `INSURANCE`, `ONLINE_INSURANCE`, `TELEHEALTH`, `SUBSCRIBERS`,
         * `WAITLIST`) start with it hidden. On a referral program, each goal also sets the rest of
         * its share buttons to suit that audience — a telehealth program keeps the public feeds
         * off, a consumer subscription turns Pinterest and Reddit on. An affiliate program has its
         * own share defaults, so only the LinkedIn default above applies to one. Omit `goal` and
         * every share button keeps its standard default. Change any of it afterward with `PATCH
         * /campaign/{id}/design`.
         *
         * When you create a referral program without `rewards`, the goal also decides the starter
         * rewards: most goals get one double-sided reward, `HEALTHCARE_PROVIDERS` gets a
         * single-sided reward, `SUBSCRIBERS` gets a four-step milestone ladder, and `WAITLIST` gets
         * a leaderboard. Every starter reward arrives switched off with a placeholder name, so the
         * program awards nothing until you set the amount and turn one on.
         *
         * `TELEHEALTH` is for consumer telehealth and wellness subscriptions, where patients refer
         * friends. `HEALTHCARE_PROVIDERS` is for provider networks and clinician-facing products,
         * where practices refer peer practices. A `TELEHEALTH` program also starts with
         * `useGrowSurfHostedLinks` on, so each referral link is a GrowSurf-hosted link; turn it off
         * with `PATCH /campaign/{id}/installation`. It also starts with `offerPageRedirectSeconds`
         * set to `10` and with starter offer-page content
         * (`referredExperience.offerPageDescription` and `offerPageSteps`). Values you send in the
         * create request are kept. `INSURANCE` replaces `ONLINE_INSURANCE`, which is still accepted
         * and behaves identically.
         *
         * New `TELEHEALTH` referral programs hide referrer names and photos in friend-facing
         * elements and hide the individual Referral Status list and leaderboard. Email reveal is
         * off, full email masking is on, and signup and conversion alerts to referrers start off.
         * Reward emails stay available. If a visible reward pays the referrer, the default share
         * messages and email subject also say the participant may earn a reward. Change these
         * settings afterward through the Design and Emails endpoints; existing and cloned programs
         * keep their saved settings.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun goal(): Optional<Goal> = goal.getOptional("goal")

        /**
         * Optional inline rewards to create with the program.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun rewards(): Optional<List<Reward>> = rewards.getOptional("rewards")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [companyName].
         *
         * Unlike [companyName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("companyName")
        @ExcludeMissing
        fun _companyName(): JsonField<String> = companyName

        /**
         * Returns the raw JSON value of [companyLogoImageUrl].
         *
         * Unlike [companyLogoImageUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("companyLogoImageUrl")
        @ExcludeMissing
        fun _companyLogoImageUrl(): JsonField<String> = companyLogoImageUrl

        /**
         * Returns the raw JSON value of [currencyIso].
         *
         * Unlike [currencyIso], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("currencyISO")
        @ExcludeMissing
        fun _currencyIso(): JsonField<String> = currencyIso

        /**
         * Returns the raw JSON value of [goal].
         *
         * Unlike [goal], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("goal") @ExcludeMissing fun _goal(): JsonField<Goal> = goal

        /**
         * Returns the raw JSON value of [rewards].
         *
         * Unlike [rewards], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("rewards") @ExcludeMissing fun _rewards(): JsonField<List<Reward>> = rewards

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var type: JsonField<Type>? = null
            private var name: JsonField<String> = JsonMissing.of()
            private var companyName: JsonField<String> = JsonMissing.of()
            private var companyLogoImageUrl: JsonField<String> = JsonMissing.of()
            private var currencyIso: JsonField<String> = JsonMissing.of()
            private var goal: JsonField<Goal> = JsonMissing.of()
            private var rewards: JsonField<MutableList<Reward>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                type = body.type
                name = body.name
                companyName = body.companyName
                companyLogoImageUrl = body.companyLogoImageUrl
                currencyIso = body.currencyIso
                goal = body.goal
                rewards = body.rewards.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The program type. Immutable after creation. */
            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<Type>) = apply { this.type = type }

            /** The program name. Defaults to a generated friendly label plus the creation date. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun companyName(companyName: String?) = companyName(JsonField.ofNullable(companyName))

            /** Alias for calling [Builder.companyName] with `companyName.orElse(null)`. */
            fun companyName(companyName: Optional<String>) = companyName(companyName.getOrNull())

            /**
             * Sets [Builder.companyName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun companyName(companyName: JsonField<String>) = apply {
                this.companyName = companyName
            }

            fun companyLogoImageUrl(companyLogoImageUrl: String?) =
                companyLogoImageUrl(JsonField.ofNullable(companyLogoImageUrl))

            /**
             * Alias for calling [Builder.companyLogoImageUrl] with
             * `companyLogoImageUrl.orElse(null)`.
             */
            fun companyLogoImageUrl(companyLogoImageUrl: Optional<String>) =
                companyLogoImageUrl(companyLogoImageUrl.getOrNull())

            /**
             * Sets [Builder.companyLogoImageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.companyLogoImageUrl] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun companyLogoImageUrl(companyLogoImageUrl: JsonField<String>) = apply {
                this.companyLogoImageUrl = companyLogoImageUrl
            }

            /**
             * ISO 4217 currency code. Defaults to USD. Chosen when the program is created and
             * immutable afterward — it cannot be changed on update.
             */
            fun currencyIso(currencyIso: String) = currencyIso(JsonField.of(currencyIso))

            /**
             * Sets [Builder.currencyIso] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currencyIso] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun currencyIso(currencyIso: JsonField<String>) = apply {
                this.currencyIso = currencyIso
            }

            /**
             * What the program is for, which seeds the share buttons and the starter rewards that
             * suit that audience. Set it when you create the program; it is not accepted on update.
             *
             * Programs whose participants refer other businesses (`CUSTOMERS`, `USERS`,
             * `B2B_SAAS_SELF_SERVICE`, `B2B_SAAS_ENTERPRISE`, `HEALTHCARE_PROVIDERS`) start with
             * the LinkedIn share button visible. Consumer, financial, education, insurance,
             * telehealth, newsletter, and waitlist programs (`B2C_SUBSCRIPTIONS`,
             * `FINANCIAL_SERVICES`, `ONLINE_EDUCATION`, `INSURANCE`, `ONLINE_INSURANCE`,
             * `TELEHEALTH`, `SUBSCRIBERS`, `WAITLIST`) start with it hidden. On a referral program,
             * each goal also sets the rest of its share buttons to suit that audience — a
             * telehealth program keeps the public feeds off, a consumer subscription turns
             * Pinterest and Reddit on. An affiliate program has its own share defaults, so only the
             * LinkedIn default above applies to one. Omit `goal` and every share button keeps its
             * standard default. Change any of it afterward with `PATCH /campaign/{id}/design`.
             *
             * When you create a referral program without `rewards`, the goal also decides the
             * starter rewards: most goals get one double-sided reward, `HEALTHCARE_PROVIDERS` gets
             * a single-sided reward, `SUBSCRIBERS` gets a four-step milestone ladder, and
             * `WAITLIST` gets a leaderboard. Every starter reward arrives switched off with a
             * placeholder name, so the program awards nothing until you set the amount and turn one
             * on.
             *
             * `TELEHEALTH` is for consumer telehealth and wellness subscriptions, where patients
             * refer friends. `HEALTHCARE_PROVIDERS` is for provider networks and clinician-facing
             * products, where practices refer peer practices. A `TELEHEALTH` program also starts
             * with `useGrowSurfHostedLinks` on, so each referral link is a GrowSurf-hosted link;
             * turn it off with `PATCH /campaign/{id}/installation`. It also starts with
             * `offerPageRedirectSeconds` set to `10` and with starter offer-page content
             * (`referredExperience.offerPageDescription` and `offerPageSteps`). Values you send in
             * the create request are kept. `INSURANCE` replaces `ONLINE_INSURANCE`, which is still
             * accepted and behaves identically.
             *
             * New `TELEHEALTH` referral programs hide referrer names and photos in friend-facing
             * elements and hide the individual Referral Status list and leaderboard. Email reveal
             * is off, full email masking is on, and signup and conversion alerts to referrers start
             * off. Reward emails stay available. If a visible reward pays the referrer, the default
             * share messages and email subject also say the participant may earn a reward. Change
             * these settings afterward through the Design and Emails endpoints; existing and cloned
             * programs keep their saved settings.
             */
            fun goal(goal: Goal) = goal(JsonField.of(goal))

            /**
             * Sets [Builder.goal] to an arbitrary JSON value.
             *
             * You should usually call [Builder.goal] with a well-typed [Goal] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun goal(goal: JsonField<Goal>) = apply { this.goal = goal }

            /** Optional inline rewards to create with the program. */
            fun rewards(rewards: List<Reward>) = rewards(JsonField.of(rewards))

            /**
             * Sets [Builder.rewards] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rewards] with a well-typed `List<Reward>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun rewards(rewards: JsonField<List<Reward>>) = apply {
                this.rewards = rewards.map { it.toMutableList() }
            }

            /**
             * Adds a single [Reward] to [rewards].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addReward(reward: Reward) = apply {
                rewards =
                    (rewards ?: JsonField.of(mutableListOf())).also {
                        checkKnown("rewards", it).add(reward)
                    }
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("type", type),
                    name,
                    companyName,
                    companyLogoImageUrl,
                    currencyIso,
                    goal,
                    (rewards ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws GrowsurfInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            type().validate()
            name()
            companyName()
            companyLogoImageUrl()
            currencyIso()
            goal().ifPresent { it.validate() }
            rewards().ifPresent { it.forEach { it.validate() } }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (type.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (companyName.asKnown().isPresent) 1 else 0) +
                (if (companyLogoImageUrl.asKnown().isPresent) 1 else 0) +
                (if (currencyIso.asKnown().isPresent) 1 else 0) +
                (goal.asKnown().getOrNull()?.validity() ?: 0) +
                (rewards.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                type == other.type &&
                name == other.name &&
                companyName == other.companyName &&
                companyLogoImageUrl == other.companyLogoImageUrl &&
                currencyIso == other.currencyIso &&
                goal == other.goal &&
                rewards == other.rewards &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                type,
                name,
                companyName,
                companyLogoImageUrl,
                currencyIso,
                goal,
                rewards,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{type=$type, name=$name, companyName=$companyName, companyLogoImageUrl=$companyLogoImageUrl, currencyIso=$currencyIso, goal=$goal, rewards=$rewards, additionalProperties=$additionalProperties}"
    }

    /**
     * What the program is for, which seeds the share buttons and the starter rewards that suit that
     * audience. Set it when you create the program; it is not accepted on update.
     *
     * Programs whose participants refer other businesses (`CUSTOMERS`, `USERS`,
     * `B2B_SAAS_SELF_SERVICE`, `B2B_SAAS_ENTERPRISE`, `HEALTHCARE_PROVIDERS`) start with the
     * LinkedIn share button visible. Consumer, financial, education, insurance, telehealth,
     * newsletter, and waitlist programs (`B2C_SUBSCRIPTIONS`, `FINANCIAL_SERVICES`,
     * `ONLINE_EDUCATION`, `INSURANCE`, `ONLINE_INSURANCE`, `TELEHEALTH`, `SUBSCRIBERS`, `WAITLIST`)
     * start with it hidden. On a referral program, each goal also sets the rest of its share
     * buttons to suit that audience — a telehealth program keeps the public feeds off, a consumer
     * subscription turns Pinterest and Reddit on. An affiliate program has its own share defaults,
     * so only the LinkedIn default above applies to one. Omit `goal` and every share button keeps
     * its standard default. Change any of it afterward with `PATCH /campaign/{id}/design`.
     *
     * When you create a referral program without `rewards`, the goal also decides the starter
     * rewards: most goals get one double-sided reward, `HEALTHCARE_PROVIDERS` gets a single-sided
     * reward, `SUBSCRIBERS` gets a four-step milestone ladder, and `WAITLIST` gets a leaderboard.
     * Every starter reward arrives switched off with a placeholder name, so the program awards
     * nothing until you set the amount and turn one on.
     *
     * `TELEHEALTH` is for consumer telehealth and wellness subscriptions, where patients refer
     * friends. `HEALTHCARE_PROVIDERS` is for provider networks and clinician-facing products, where
     * practices refer peer practices. A `TELEHEALTH` program also starts with
     * `useGrowSurfHostedLinks` on, so each referral link is a GrowSurf-hosted link; turn it off
     * with `PATCH /campaign/{id}/installation`. It also starts with `offerPageRedirectSeconds` set
     * to `10` and with starter offer-page content (`referredExperience.offerPageDescription` and
     * `offerPageSteps`). Values you send in the create request are kept. `INSURANCE` replaces
     * `ONLINE_INSURANCE`, which is still accepted and behaves identically.
     *
     * New `TELEHEALTH` referral programs hide referrer names and photos in friend-facing elements
     * and hide the individual Referral Status list and leaderboard. Email reveal is off, full email
     * masking is on, and signup and conversion alerts to referrers start off. Reward emails stay
     * available. If a visible reward pays the referrer, the default share messages and email
     * subject also say the participant may earn a reward. Change these settings afterward through
     * the Design and Emails endpoints; existing and cloned programs keep their saved settings.
     */
    class Goal @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val CUSTOMERS = of("CUSTOMERS")

            @JvmField val USERS = of("USERS")

            @JvmField val SUBSCRIBERS = of("SUBSCRIBERS")

            @JvmField val WAITLIST = of("WAITLIST")

            @JvmField val B2B_SAAS_SELF_SERVICE = of("B2B_SAAS_SELF_SERVICE")

            @JvmField val B2B_SAAS_ENTERPRISE = of("B2B_SAAS_ENTERPRISE")

            @JvmField val B2C_SUBSCRIPTIONS = of("B2C_SUBSCRIPTIONS")

            @JvmField val FINANCIAL_SERVICES = of("FINANCIAL_SERVICES")

            @JvmField val ONLINE_EDUCATION = of("ONLINE_EDUCATION")

            @JvmField val INSURANCE = of("INSURANCE")

            @JvmField val ONLINE_INSURANCE = of("ONLINE_INSURANCE")

            @JvmField val TELEHEALTH = of("TELEHEALTH")

            @JvmField val HEALTHCARE_PROVIDERS = of("HEALTHCARE_PROVIDERS")

            @JvmStatic fun of(value: String) = Goal(JsonField.of(value))
        }

        /** An enum containing [Goal]'s known values. */
        enum class Known {
            CUSTOMERS,
            USERS,
            SUBSCRIBERS,
            WAITLIST,
            B2B_SAAS_SELF_SERVICE,
            B2B_SAAS_ENTERPRISE,
            B2C_SUBSCRIPTIONS,
            FINANCIAL_SERVICES,
            ONLINE_EDUCATION,
            INSURANCE,
            ONLINE_INSURANCE,
            TELEHEALTH,
            HEALTHCARE_PROVIDERS,
        }

        /**
         * An enum containing [Goal]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Goal] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CUSTOMERS,
            USERS,
            SUBSCRIBERS,
            WAITLIST,
            B2B_SAAS_SELF_SERVICE,
            B2B_SAAS_ENTERPRISE,
            B2C_SUBSCRIPTIONS,
            FINANCIAL_SERVICES,
            ONLINE_EDUCATION,
            INSURANCE,
            ONLINE_INSURANCE,
            TELEHEALTH,
            HEALTHCARE_PROVIDERS,
            /** An enum member indicating that [Goal] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CUSTOMERS -> Value.CUSTOMERS
                USERS -> Value.USERS
                SUBSCRIBERS -> Value.SUBSCRIBERS
                WAITLIST -> Value.WAITLIST
                B2B_SAAS_SELF_SERVICE -> Value.B2B_SAAS_SELF_SERVICE
                B2B_SAAS_ENTERPRISE -> Value.B2B_SAAS_ENTERPRISE
                B2C_SUBSCRIPTIONS -> Value.B2C_SUBSCRIPTIONS
                FINANCIAL_SERVICES -> Value.FINANCIAL_SERVICES
                ONLINE_EDUCATION -> Value.ONLINE_EDUCATION
                INSURANCE -> Value.INSURANCE
                ONLINE_INSURANCE -> Value.ONLINE_INSURANCE
                TELEHEALTH -> Value.TELEHEALTH
                HEALTHCARE_PROVIDERS -> Value.HEALTHCARE_PROVIDERS
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws GrowsurfInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CUSTOMERS -> Known.CUSTOMERS
                USERS -> Known.USERS
                SUBSCRIBERS -> Known.SUBSCRIBERS
                WAITLIST -> Known.WAITLIST
                B2B_SAAS_SELF_SERVICE -> Known.B2B_SAAS_SELF_SERVICE
                B2B_SAAS_ENTERPRISE -> Known.B2B_SAAS_ENTERPRISE
                B2C_SUBSCRIPTIONS -> Known.B2C_SUBSCRIPTIONS
                FINANCIAL_SERVICES -> Known.FINANCIAL_SERVICES
                ONLINE_EDUCATION -> Known.ONLINE_EDUCATION
                INSURANCE -> Known.INSURANCE
                ONLINE_INSURANCE -> Known.ONLINE_INSURANCE
                TELEHEALTH -> Known.TELEHEALTH
                HEALTHCARE_PROVIDERS -> Known.HEALTHCARE_PROVIDERS
                else -> throw GrowsurfInvalidDataException("Unknown Goal: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws GrowsurfInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                GrowsurfInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws GrowsurfInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Goal = apply {
            if (validated) {
                return@apply
            }

            known()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Goal && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The program type. Immutable after creation. */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val REFERRAL = of("REFERRAL")

            @JvmField val AFFILIATE = of("AFFILIATE")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            REFERRAL,
            AFFILIATE,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REFERRAL,
            AFFILIATE,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                REFERRAL -> Value.REFERRAL
                AFFILIATE -> Value.AFFILIATE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws GrowsurfInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                REFERRAL -> Known.REFERRAL
                AFFILIATE -> Known.AFFILIATE
                else -> throw GrowsurfInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws GrowsurfInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                GrowsurfInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws GrowsurfInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Type = apply {
            if (validated) {
                return@apply
            }

            known()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Request body for creating a campaign reward. `type` is required and must be compatible with
     * the program type.
     */
    class Reward
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val type: JsonField<Type>,
        private val title: JsonField<String>,
        private val description: JsonField<String>,
        private val event: JsonField<RewardEvent>,
        private val referralDescription: JsonField<String>,
        private val imageUrl: JsonField<String>,
        private val imageIconKey: JsonField<ImageIconKey>,
        private val isVisible: JsonField<Boolean>,
        private val isUnlimited: JsonField<Boolean>,
        private val referredRewardUpfront: JsonField<Boolean>,
        private val limit: JsonField<Long>,
        private val conversionsRequired: JsonField<Long>,
        private val numberOfWinners: JsonField<Long>,
        private val order: JsonField<Long>,
        private val limitDuration: JsonField<LimitDuration>,
        private val nextMilestonePrefix: JsonField<String>,
        private val nextMilestoneSuffix: JsonField<String>,
        private val couponCode: JsonField<String>,
        private val referralCouponCode: JsonField<String>,
        private val metadata: JsonField<Metadata>,
        private val commissionStructure: JsonField<CommissionStructure>,
        private val value: JsonField<RewardTaxValuation>,
        private val referredValue: JsonField<RewardTaxValuation>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("event") @ExcludeMissing event: JsonField<RewardEvent> = JsonMissing.of(),
            @JsonProperty("referralDescription")
            @ExcludeMissing
            referralDescription: JsonField<String> = JsonMissing.of(),
            @JsonProperty("imageUrl")
            @ExcludeMissing
            imageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("imageIconKey")
            @ExcludeMissing
            imageIconKey: JsonField<ImageIconKey> = JsonMissing.of(),
            @JsonProperty("isVisible")
            @ExcludeMissing
            isVisible: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isUnlimited")
            @ExcludeMissing
            isUnlimited: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("referredRewardUpfront")
            @ExcludeMissing
            referredRewardUpfront: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("conversionsRequired")
            @ExcludeMissing
            conversionsRequired: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("numberOfWinners")
            @ExcludeMissing
            numberOfWinners: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("order") @ExcludeMissing order: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("limitDuration")
            @ExcludeMissing
            limitDuration: JsonField<LimitDuration> = JsonMissing.of(),
            @JsonProperty("nextMilestonePrefix")
            @ExcludeMissing
            nextMilestonePrefix: JsonField<String> = JsonMissing.of(),
            @JsonProperty("nextMilestoneSuffix")
            @ExcludeMissing
            nextMilestoneSuffix: JsonField<String> = JsonMissing.of(),
            @JsonProperty("couponCode")
            @ExcludeMissing
            couponCode: JsonField<String> = JsonMissing.of(),
            @JsonProperty("referralCouponCode")
            @ExcludeMissing
            referralCouponCode: JsonField<String> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("commissionStructure")
            @ExcludeMissing
            commissionStructure: JsonField<CommissionStructure> = JsonMissing.of(),
            @JsonProperty("value")
            @ExcludeMissing
            value: JsonField<RewardTaxValuation> = JsonMissing.of(),
            @JsonProperty("referredValue")
            @ExcludeMissing
            referredValue: JsonField<RewardTaxValuation> = JsonMissing.of(),
        ) : this(
            type,
            title,
            description,
            event,
            referralDescription,
            imageUrl,
            imageIconKey,
            isVisible,
            isUnlimited,
            referredRewardUpfront,
            limit,
            conversionsRequired,
            numberOfWinners,
            order,
            limitDuration,
            nextMilestonePrefix,
            nextMilestoneSuffix,
            couponCode,
            referralCouponCode,
            metadata,
            commissionStructure,
            value,
            referredValue,
            mutableMapOf(),
        )

        /**
         * The reward type. Immutable after creation.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun type(): Type = type.getRequired("type")

        /**
         * The reward title (internal label). Up to 100 characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * The reward description shown to the referrer. Up to 255 characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * The event that earns this Campaign Reward. Applies to `SINGLE_SIDED`, `DOUBLE_SIDED`, and
         * `MILESTONE` rewards. When omitted, the Campaign Reward uses `CONVERSION`. `LEAD` requires
         * the program's `installation.referralTrigger` to be `CUSTOM`.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun event(): Optional<RewardEvent> = event.getOptional("event")

        /**
         * The reward description shown to the referred friend (double-sided rewards). Up to 255
         * characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referralDescription(): Optional<String> =
            referralDescription.getOptional("referralDescription")

        /**
         * An image URL for the reward.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun imageUrl(): Optional<String> = imageUrl.getOptional("imageUrl")

        /**
         * The starter icon shown for the reward, or `null` when `imageUrl` is your own image.
         * Participant pages draw this icon in your program's accent color. Also set `imageUrl` to
         * the icon's image so the iOS and Android SDKs can show it. Sending `imageUrl` without
         * `imageIconKey` clears it.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun imageIconKey(): Optional<ImageIconKey> = imageIconKey.getOptional("imageIconKey")

        /**
         * Whether the reward is enabled. When `false`, the reward is disabled: it is hidden from
         * participants (including those who already earned it) and no longer awarded.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isVisible(): Optional<Boolean> = isVisible.getOptional("isVisible")

        /**
         * Whether the reward can be earned an unlimited number of times. Defaults to `true` except
         * `MILESTONE` rewards, which can only be earned once.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isUnlimited(): Optional<Boolean> = isUnlimited.getOptional("isUnlimited")

        /**
         * For double-sided rewards, deliver the referred friend's reward upfront as a discount.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referredRewardUpfront(): Optional<Boolean> =
            referredRewardUpfront.getOptional("referredRewardUpfront")

        /**
         * The number of times a participant can earn the reward (overridden by `isUnlimited`).
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun limit(): Optional<Long> = limit.getOptional("limit")

        /**
         * The number of referrals required to earn the reward.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun conversionsRequired(): Optional<Long> =
            conversionsRequired.getOptional("conversionsRequired")

        /**
         * The number of winners. Only applies to `LEADERBOARD` rewards: when `limitDuration` is
         * `PER_MONTH` this many top referrers win each month, otherwise this many win in total.
         * Defaults to `3` when omitted.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun numberOfWinners(): Optional<Long> = numberOfWinners.getOptional("numberOfWinners")

        /**
         * The display order of the reward.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun order(): Optional<Long> = order.getOptional("order")

        /**
         * The window over which `limit` applies.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun limitDuration(): Optional<LimitDuration> = limitDuration.getOptional("limitDuration")

        /**
         * Text shown before a participant's referral count in milestone-progress copy (e.g. "You
         * are only"). Applies to `MILESTONE` rewards. Up to 255 characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun nextMilestonePrefix(): Optional<String> =
            nextMilestonePrefix.getOptional("nextMilestonePrefix")

        /**
         * Text shown after a participant's referral count in milestone-progress copy (e.g.
         * "referrals away from your next reward!"). Applies to `MILESTONE` rewards. Up to 255
         * characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun nextMilestoneSuffix(): Optional<String> =
            nextMilestoneSuffix.getOptional("nextMilestoneSuffix")

        /**
         * Legacy static coupon code shown to the referrer in the reward-won email and webhook.
         * Display text only (GrowSurf does not create or validate it); superseded by a connected
         * billing integration's issued coupon when one exists. Up to 100 characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun couponCode(): Optional<String> = couponCode.getOptional("couponCode")

        /**
         * Legacy static coupon code shown to the referred friend in the reward-won email and
         * webhook (double-sided rewards). Same caveats as `couponCode`: display text only,
         * superseded by a connected billing integration's issued coupon when one exists. Up to 100
         * characters.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referralCouponCode(): Optional<String> =
            referralCouponCode.getOptional("referralCouponCode")

        /**
         * Custom key/value metadata (single-level; values are stored as strings).
         *
         * Each value must be a string, number, or boolean of up to 500 characters. Each key must
         * have 1 to 40 characters once camelCased, and two keys that camelCase to the same key are
         * rejected. Up to 50 keys. An entry that breaks these rules returns `400`.
         *
         * For `DOUBLE_SIDED` rewards in referral programs, `rewardAmount` is the referrer’s amount
         * and `referredRewardAmount` is the friend’s amount. If `referredRewardAmount` is absent,
         * both use `rewardAmount`. New or changed positive numeric amounts must use whole units for
         * currencies without decimals, such as JPY, and no more than two decimal places for other
         * currencies, including USD and KWD. Excess precision is rejected rather than rounded,
         * including when you clone a program. Existing unchanged amounts and earned rewards keep
         * their saved values.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * The affiliate commission structure (AFFILIATE rewards only).
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun commissionStructure(): Optional<CommissionStructure> =
            commissionStructure.getOptional("commissionStructure")

        /**
         * Tax valuation for the reward (the referrer's side of a double-sided reward). Used by tax
         * documentation / 1099 reporting.
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun value(): Optional<RewardTaxValuation> = value.getOptional("value")

        /**
         * Tax treatment override for the referred friend's side of a double-sided reward. Defaults
         * to not tax-reportable (a purchase rebate).
         *
         * @throws GrowsurfInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referredValue(): Optional<RewardTaxValuation> =
            referredValue.getOptional("referredValue")

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /** Returns the raw JSON value of [event]. */
        @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<RewardEvent> = event

        /**
         * Returns the raw JSON value of [referralDescription].
         *
         * Unlike [referralDescription], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("referralDescription")
        @ExcludeMissing
        fun _referralDescription(): JsonField<String> = referralDescription

        /**
         * Returns the raw JSON value of [imageUrl].
         *
         * Unlike [imageUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("imageUrl") @ExcludeMissing fun _imageUrl(): JsonField<String> = imageUrl

        /**
         * Returns the raw JSON value of [imageIconKey].
         *
         * Unlike [imageIconKey], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("imageIconKey")
        @ExcludeMissing
        fun _imageIconKey(): JsonField<ImageIconKey> = imageIconKey

        /**
         * Returns the raw JSON value of [isVisible].
         *
         * Unlike [isVisible], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isVisible") @ExcludeMissing fun _isVisible(): JsonField<Boolean> = isVisible

        /**
         * Returns the raw JSON value of [isUnlimited].
         *
         * Unlike [isUnlimited], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isUnlimited")
        @ExcludeMissing
        fun _isUnlimited(): JsonField<Boolean> = isUnlimited

        /**
         * Returns the raw JSON value of [referredRewardUpfront].
         *
         * Unlike [referredRewardUpfront], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("referredRewardUpfront")
        @ExcludeMissing
        fun _referredRewardUpfront(): JsonField<Boolean> = referredRewardUpfront

        /**
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<Long> = limit

        /**
         * Returns the raw JSON value of [conversionsRequired].
         *
         * Unlike [conversionsRequired], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("conversionsRequired")
        @ExcludeMissing
        fun _conversionsRequired(): JsonField<Long> = conversionsRequired

        /**
         * Returns the raw JSON value of [numberOfWinners].
         *
         * Unlike [numberOfWinners], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("numberOfWinners")
        @ExcludeMissing
        fun _numberOfWinners(): JsonField<Long> = numberOfWinners

        /**
         * Returns the raw JSON value of [order].
         *
         * Unlike [order], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("order") @ExcludeMissing fun _order(): JsonField<Long> = order

        /**
         * Returns the raw JSON value of [limitDuration].
         *
         * Unlike [limitDuration], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("limitDuration")
        @ExcludeMissing
        fun _limitDuration(): JsonField<LimitDuration> = limitDuration

        /**
         * Returns the raw JSON value of [nextMilestonePrefix].
         *
         * Unlike [nextMilestonePrefix], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("nextMilestonePrefix")
        @ExcludeMissing
        fun _nextMilestonePrefix(): JsonField<String> = nextMilestonePrefix

        /**
         * Returns the raw JSON value of [nextMilestoneSuffix].
         *
         * Unlike [nextMilestoneSuffix], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("nextMilestoneSuffix")
        @ExcludeMissing
        fun _nextMilestoneSuffix(): JsonField<String> = nextMilestoneSuffix

        /**
         * Returns the raw JSON value of [couponCode].
         *
         * Unlike [couponCode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("couponCode")
        @ExcludeMissing
        fun _couponCode(): JsonField<String> = couponCode

        /**
         * Returns the raw JSON value of [referralCouponCode].
         *
         * Unlike [referralCouponCode], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("referralCouponCode")
        @ExcludeMissing
        fun _referralCouponCode(): JsonField<String> = referralCouponCode

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [commissionStructure].
         *
         * Unlike [commissionStructure], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("commissionStructure")
        @ExcludeMissing
        fun _commissionStructure(): JsonField<CommissionStructure> = commissionStructure

        /**
         * Returns the raw JSON value of [value].
         *
         * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<RewardTaxValuation> = value

        /**
         * Returns the raw JSON value of [referredValue].
         *
         * Unlike [referredValue], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("referredValue")
        @ExcludeMissing
        fun _referredValue(): JsonField<RewardTaxValuation> = referredValue

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Reward].
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Reward]. */
        class Builder internal constructor() {

            private var type: JsonField<Type>? = null
            private var title: JsonField<String> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var event: JsonField<RewardEvent> = JsonMissing.of()
            private var referralDescription: JsonField<String> = JsonMissing.of()
            private var imageUrl: JsonField<String> = JsonMissing.of()
            private var imageIconKey: JsonField<ImageIconKey> = JsonMissing.of()
            private var isVisible: JsonField<Boolean> = JsonMissing.of()
            private var isUnlimited: JsonField<Boolean> = JsonMissing.of()
            private var referredRewardUpfront: JsonField<Boolean> = JsonMissing.of()
            private var limit: JsonField<Long> = JsonMissing.of()
            private var conversionsRequired: JsonField<Long> = JsonMissing.of()
            private var numberOfWinners: JsonField<Long> = JsonMissing.of()
            private var order: JsonField<Long> = JsonMissing.of()
            private var limitDuration: JsonField<LimitDuration> = JsonMissing.of()
            private var nextMilestonePrefix: JsonField<String> = JsonMissing.of()
            private var nextMilestoneSuffix: JsonField<String> = JsonMissing.of()
            private var couponCode: JsonField<String> = JsonMissing.of()
            private var referralCouponCode: JsonField<String> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var commissionStructure: JsonField<CommissionStructure> = JsonMissing.of()
            private var value: JsonField<RewardTaxValuation> = JsonMissing.of()
            private var referredValue: JsonField<RewardTaxValuation> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(reward: Reward) = apply {
                type = reward.type
                title = reward.title
                description = reward.description
                event = reward.event
                referralDescription = reward.referralDescription
                imageUrl = reward.imageUrl
                imageIconKey = reward.imageIconKey
                isVisible = reward.isVisible
                isUnlimited = reward.isUnlimited
                referredRewardUpfront = reward.referredRewardUpfront
                limit = reward.limit
                conversionsRequired = reward.conversionsRequired
                numberOfWinners = reward.numberOfWinners
                order = reward.order
                limitDuration = reward.limitDuration
                nextMilestonePrefix = reward.nextMilestonePrefix
                nextMilestoneSuffix = reward.nextMilestoneSuffix
                couponCode = reward.couponCode
                referralCouponCode = reward.referralCouponCode
                metadata = reward.metadata
                commissionStructure = reward.commissionStructure
                value = reward.value
                referredValue = reward.referredValue
                additionalProperties = reward.additionalProperties.toMutableMap()
            }

            /** The reward type. Immutable after creation. */
            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<Type>) = apply { this.type = type }

            /** The reward title (internal label). Up to 100 characters. */
            fun title(title: String) = title(JsonField.of(title))

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            /** The reward description shown to the referrer. Up to 255 characters. */
            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /**
             * The event that earns this Campaign Reward. Applies to `SINGLE_SIDED`, `DOUBLE_SIDED`,
             * and `MILESTONE` rewards. When omitted, the Campaign Reward uses `CONVERSION`. `LEAD`
             * requires the program's `installation.referralTrigger` to be `CUSTOM`.
             */
            fun event(event: RewardEvent) = event(JsonField.of(event))

            /** Sets [Builder.event] to an arbitrary JSON value. */
            fun event(event: JsonField<RewardEvent>) = apply { this.event = event }

            /**
             * The reward description shown to the referred friend (double-sided rewards). Up to 255
             * characters.
             */
            fun referralDescription(referralDescription: String?) =
                referralDescription(JsonField.ofNullable(referralDescription))

            /**
             * Alias for calling [Builder.referralDescription] with
             * `referralDescription.orElse(null)`.
             */
            fun referralDescription(referralDescription: Optional<String>) =
                referralDescription(referralDescription.getOrNull())

            /**
             * Sets [Builder.referralDescription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referralDescription] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun referralDescription(referralDescription: JsonField<String>) = apply {
                this.referralDescription = referralDescription
            }

            /** An image URL for the reward. */
            fun imageUrl(imageUrl: String?) = imageUrl(JsonField.ofNullable(imageUrl))

            /** Alias for calling [Builder.imageUrl] with `imageUrl.orElse(null)`. */
            fun imageUrl(imageUrl: Optional<String>) = imageUrl(imageUrl.getOrNull())

            /**
             * Sets [Builder.imageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.imageUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun imageUrl(imageUrl: JsonField<String>) = apply { this.imageUrl = imageUrl }

            /**
             * The starter icon shown for the reward, or `null` when `imageUrl` is your own image.
             * Participant pages draw this icon in your program's accent color. Also set `imageUrl`
             * to the icon's image so the iOS and Android SDKs can show it. Sending `imageUrl`
             * without `imageIconKey` clears it.
             */
            fun imageIconKey(imageIconKey: ImageIconKey?) =
                imageIconKey(JsonField.ofNullable(imageIconKey))

            /** Alias for calling [Builder.imageIconKey] with `imageIconKey.orElse(null)`. */
            fun imageIconKey(imageIconKey: Optional<ImageIconKey>) =
                imageIconKey(imageIconKey.getOrNull())

            /**
             * Sets [Builder.imageIconKey] to an arbitrary JSON value.
             *
             * You should usually call [Builder.imageIconKey] with a well-typed [ImageIconKey] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun imageIconKey(imageIconKey: JsonField<ImageIconKey>) = apply {
                this.imageIconKey = imageIconKey
            }

            /**
             * Whether the reward is enabled. When `false`, the reward is disabled: it is hidden
             * from participants (including those who already earned it) and no longer awarded.
             */
            fun isVisible(isVisible: Boolean) = isVisible(JsonField.of(isVisible))

            /**
             * Sets [Builder.isVisible] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isVisible] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isVisible(isVisible: JsonField<Boolean>) = apply { this.isVisible = isVisible }

            /**
             * Whether the reward can be earned an unlimited number of times. Defaults to `true`
             * except `MILESTONE` rewards, which can only be earned once.
             */
            fun isUnlimited(isUnlimited: Boolean) = isUnlimited(JsonField.of(isUnlimited))

            /**
             * Sets [Builder.isUnlimited] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isUnlimited] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isUnlimited(isUnlimited: JsonField<Boolean>) = apply {
                this.isUnlimited = isUnlimited
            }

            /**
             * For double-sided rewards, deliver the referred friend's reward upfront as a discount.
             */
            fun referredRewardUpfront(referredRewardUpfront: Boolean) =
                referredRewardUpfront(JsonField.of(referredRewardUpfront))

            /**
             * Sets [Builder.referredRewardUpfront] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referredRewardUpfront] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun referredRewardUpfront(referredRewardUpfront: JsonField<Boolean>) = apply {
                this.referredRewardUpfront = referredRewardUpfront
            }

            /**
             * The number of times a participant can earn the reward (overridden by `isUnlimited`).
             */
            fun limit(limit: Long) = limit(JsonField.of(limit))

            /**
             * Sets [Builder.limit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limit] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun limit(limit: JsonField<Long>) = apply { this.limit = limit }

            /** The number of referrals required to earn the reward. */
            fun conversionsRequired(conversionsRequired: Long) =
                conversionsRequired(JsonField.of(conversionsRequired))

            /**
             * Sets [Builder.conversionsRequired] to an arbitrary JSON value.
             *
             * You should usually call [Builder.conversionsRequired] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun conversionsRequired(conversionsRequired: JsonField<Long>) = apply {
                this.conversionsRequired = conversionsRequired
            }

            /**
             * The number of winners. Only applies to `LEADERBOARD` rewards: when `limitDuration` is
             * `PER_MONTH` this many top referrers win each month, otherwise this many win in total.
             * Defaults to `3` when omitted.
             */
            fun numberOfWinners(numberOfWinners: Long) =
                numberOfWinners(JsonField.of(numberOfWinners))

            /**
             * Sets [Builder.numberOfWinners] to an arbitrary JSON value.
             *
             * You should usually call [Builder.numberOfWinners] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun numberOfWinners(numberOfWinners: JsonField<Long>) = apply {
                this.numberOfWinners = numberOfWinners
            }

            /** The display order of the reward. */
            fun order(order: Long) = order(JsonField.of(order))

            /**
             * Sets [Builder.order] to an arbitrary JSON value.
             *
             * You should usually call [Builder.order] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun order(order: JsonField<Long>) = apply { this.order = order }

            /** The window over which `limit` applies. */
            fun limitDuration(limitDuration: LimitDuration) =
                limitDuration(JsonField.of(limitDuration))

            /**
             * Sets [Builder.limitDuration] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limitDuration] with a well-typed [LimitDuration]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun limitDuration(limitDuration: JsonField<LimitDuration>) = apply {
                this.limitDuration = limitDuration
            }

            /**
             * Text shown before a participant's referral count in milestone-progress copy (e.g.
             * "You are only"). Applies to `MILESTONE` rewards. Up to 255 characters.
             */
            fun nextMilestonePrefix(nextMilestonePrefix: String?) =
                nextMilestonePrefix(JsonField.ofNullable(nextMilestonePrefix))

            /**
             * Alias for calling [Builder.nextMilestonePrefix] with
             * `nextMilestonePrefix.orElse(null)`.
             */
            fun nextMilestonePrefix(nextMilestonePrefix: Optional<String>) =
                nextMilestonePrefix(nextMilestonePrefix.getOrNull())

            /**
             * Sets [Builder.nextMilestonePrefix] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nextMilestonePrefix] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun nextMilestonePrefix(nextMilestonePrefix: JsonField<String>) = apply {
                this.nextMilestonePrefix = nextMilestonePrefix
            }

            /**
             * Text shown after a participant's referral count in milestone-progress copy (e.g.
             * "referrals away from your next reward!"). Applies to `MILESTONE` rewards. Up to 255
             * characters.
             */
            fun nextMilestoneSuffix(nextMilestoneSuffix: String?) =
                nextMilestoneSuffix(JsonField.ofNullable(nextMilestoneSuffix))

            /**
             * Alias for calling [Builder.nextMilestoneSuffix] with
             * `nextMilestoneSuffix.orElse(null)`.
             */
            fun nextMilestoneSuffix(nextMilestoneSuffix: Optional<String>) =
                nextMilestoneSuffix(nextMilestoneSuffix.getOrNull())

            /**
             * Sets [Builder.nextMilestoneSuffix] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nextMilestoneSuffix] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun nextMilestoneSuffix(nextMilestoneSuffix: JsonField<String>) = apply {
                this.nextMilestoneSuffix = nextMilestoneSuffix
            }

            /**
             * Legacy static coupon code shown to the referrer in the reward-won email and webhook.
             * Display text only (GrowSurf does not create or validate it); superseded by a
             * connected billing integration's issued coupon when one exists. Up to 100 characters.
             */
            fun couponCode(couponCode: String?) = couponCode(JsonField.ofNullable(couponCode))

            /** Alias for calling [Builder.couponCode] with `couponCode.orElse(null)`. */
            fun couponCode(couponCode: Optional<String>) = couponCode(couponCode.getOrNull())

            /**
             * Sets [Builder.couponCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.couponCode] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun couponCode(couponCode: JsonField<String>) = apply { this.couponCode = couponCode }

            /**
             * Legacy static coupon code shown to the referred friend in the reward-won email and
             * webhook (double-sided rewards). Same caveats as `couponCode`: display text only,
             * superseded by a connected billing integration's issued coupon when one exists. Up to
             * 100 characters.
             */
            fun referralCouponCode(referralCouponCode: String?) =
                referralCouponCode(JsonField.ofNullable(referralCouponCode))

            /**
             * Alias for calling [Builder.referralCouponCode] with
             * `referralCouponCode.orElse(null)`.
             */
            fun referralCouponCode(referralCouponCode: Optional<String>) =
                referralCouponCode(referralCouponCode.getOrNull())

            /**
             * Sets [Builder.referralCouponCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referralCouponCode] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun referralCouponCode(referralCouponCode: JsonField<String>) = apply {
                this.referralCouponCode = referralCouponCode
            }

            /**
             * Custom key/value metadata (single-level; values are stored as strings).
             *
             * Each value must be a string, number, or boolean of up to 500 characters. Each key
             * must have 1 to 40 characters once camelCased, and two keys that camelCase to the same
             * key are rejected. Up to 50 keys. An entry that breaks these rules returns `400`.
             *
             * For `DOUBLE_SIDED` rewards in referral programs, `rewardAmount` is the referrer’s
             * amount and `referredRewardAmount` is the friend’s amount. If `referredRewardAmount`
             * is absent, both use `rewardAmount`. New or changed positive numeric amounts must use
             * whole units for currencies without decimals, such as JPY, and no more than two
             * decimal places for other currencies, including USD and KWD. Excess precision is
             * rejected rather than rounded, including when you clone a program. Existing unchanged
             * amounts and earned rewards keep their saved values.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /** The affiliate commission structure (AFFILIATE rewards only). */
            fun commissionStructure(commissionStructure: CommissionStructure) =
                commissionStructure(JsonField.of(commissionStructure))

            /**
             * Sets [Builder.commissionStructure] to an arbitrary JSON value.
             *
             * You should usually call [Builder.commissionStructure] with a well-typed
             * [CommissionStructure] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun commissionStructure(commissionStructure: JsonField<CommissionStructure>) = apply {
                this.commissionStructure = commissionStructure
            }

            /**
             * Tax valuation for the reward (the referrer's side of a double-sided reward). Used by
             * tax documentation / 1099 reporting.
             */
            fun value(value: RewardTaxValuation) = value(JsonField.of(value))

            /**
             * Sets [Builder.value] to an arbitrary JSON value.
             *
             * You should usually call [Builder.value] with a well-typed [RewardTaxValuation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun value(value: JsonField<RewardTaxValuation>) = apply { this.value = value }

            /**
             * Tax treatment override for the referred friend's side of a double-sided reward.
             * Defaults to the program's confirmed default.
             */
            fun referredValue(referredValue: RewardTaxValuation) =
                referredValue(JsonField.of(referredValue))

            /**
             * Sets [Builder.referredValue] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referredValue] with a well-typed
             * [RewardTaxValuation] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun referredValue(referredValue: JsonField<RewardTaxValuation>) = apply {
                this.referredValue = referredValue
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
             * Returns an immutable instance of [Reward].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Reward =
                Reward(
                    checkRequired("type", type),
                    title,
                    description,
                    event,
                    referralDescription,
                    imageUrl,
                    imageIconKey,
                    isVisible,
                    isUnlimited,
                    referredRewardUpfront,
                    limit,
                    conversionsRequired,
                    numberOfWinners,
                    order,
                    limitDuration,
                    nextMilestonePrefix,
                    nextMilestoneSuffix,
                    couponCode,
                    referralCouponCode,
                    metadata,
                    commissionStructure,
                    value,
                    referredValue,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws GrowsurfInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Reward = apply {
            if (validated) {
                return@apply
            }

            type().validate()
            title()
            description()
            event().ifPresent { it.validate() }
            referralDescription()
            imageUrl()
            imageIconKey().ifPresent { it.validate() }
            isVisible()
            isUnlimited()
            referredRewardUpfront()
            limit()
            conversionsRequired()
            numberOfWinners()
            order()
            limitDuration().ifPresent { it.validate() }
            nextMilestonePrefix()
            nextMilestoneSuffix()
            couponCode()
            referralCouponCode()
            metadata().ifPresent { it.validate() }
            commissionStructure().ifPresent { it.validate() }
            value().ifPresent { it.validate() }
            referredValue().ifPresent { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (type.asKnown().getOrNull()?.validity() ?: 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (event.asKnown().getOrNull()?.validity() ?: 0) +
                (if (referralDescription.asKnown().isPresent) 1 else 0) +
                (if (imageUrl.asKnown().isPresent) 1 else 0) +
                (imageIconKey.asKnown().getOrNull()?.validity() ?: 0) +
                (if (isVisible.asKnown().isPresent) 1 else 0) +
                (if (isUnlimited.asKnown().isPresent) 1 else 0) +
                (if (referredRewardUpfront.asKnown().isPresent) 1 else 0) +
                (if (limit.asKnown().isPresent) 1 else 0) +
                (if (conversionsRequired.asKnown().isPresent) 1 else 0) +
                (if (numberOfWinners.asKnown().isPresent) 1 else 0) +
                (if (order.asKnown().isPresent) 1 else 0) +
                (limitDuration.asKnown().getOrNull()?.validity() ?: 0) +
                (if (nextMilestonePrefix.asKnown().isPresent) 1 else 0) +
                (if (nextMilestoneSuffix.asKnown().isPresent) 1 else 0) +
                (if (couponCode.asKnown().isPresent) 1 else 0) +
                (if (referralCouponCode.asKnown().isPresent) 1 else 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (commissionStructure.asKnown().getOrNull()?.validity() ?: 0) +
                (value.asKnown().getOrNull()?.validity() ?: 0) +
                (referredValue.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Reward &&
                type == other.type &&
                title == other.title &&
                description == other.description &&
                event == other.event &&
                referralDescription == other.referralDescription &&
                imageUrl == other.imageUrl &&
                imageIconKey == other.imageIconKey &&
                isVisible == other.isVisible &&
                isUnlimited == other.isUnlimited &&
                referredRewardUpfront == other.referredRewardUpfront &&
                limit == other.limit &&
                conversionsRequired == other.conversionsRequired &&
                numberOfWinners == other.numberOfWinners &&
                order == other.order &&
                limitDuration == other.limitDuration &&
                nextMilestonePrefix == other.nextMilestonePrefix &&
                nextMilestoneSuffix == other.nextMilestoneSuffix &&
                couponCode == other.couponCode &&
                referralCouponCode == other.referralCouponCode &&
                metadata == other.metadata &&
                commissionStructure == other.commissionStructure &&
                value == other.value &&
                referredValue == other.referredValue &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                type,
                title,
                description,
                event,
                referralDescription,
                imageUrl,
                imageIconKey,
                isVisible,
                isUnlimited,
                referredRewardUpfront,
                limit,
                conversionsRequired,
                numberOfWinners,
                order,
                limitDuration,
                nextMilestonePrefix,
                nextMilestoneSuffix,
                couponCode,
                referralCouponCode,
                metadata,
                commissionStructure,
                value,
                referredValue,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Reward{type=$type, title=$title, description=$description, event=$event, referralDescription=$referralDescription, imageUrl=$imageUrl, imageIconKey=$imageIconKey, isVisible=$isVisible, isUnlimited=$isUnlimited, referredRewardUpfront=$referredRewardUpfront, limit=$limit, conversionsRequired=$conversionsRequired, numberOfWinners=$numberOfWinners, order=$order, limitDuration=$limitDuration, nextMilestonePrefix=$nextMilestonePrefix, nextMilestoneSuffix=$nextMilestoneSuffix, couponCode=$couponCode, referralCouponCode=$referralCouponCode, metadata=$metadata, commissionStructure=$commissionStructure, value=$value, referredValue=$referredValue, additionalProperties=$additionalProperties}"

        /** The reward type. Immutable after creation. */
        class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val SINGLE_SIDED = of("SINGLE_SIDED")

                @JvmField val DOUBLE_SIDED = of("DOUBLE_SIDED")

                @JvmField val MILESTONE = of("MILESTONE")

                @JvmField val LEADERBOARD = of("LEADERBOARD")

                @JvmField val AFFILIATE = of("AFFILIATE")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                SINGLE_SIDED,
                DOUBLE_SIDED,
                MILESTONE,
                LEADERBOARD,
                AFFILIATE,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SINGLE_SIDED,
                DOUBLE_SIDED,
                MILESTONE,
                LEADERBOARD,
                AFFILIATE,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    SINGLE_SIDED -> Value.SINGLE_SIDED
                    DOUBLE_SIDED -> Value.DOUBLE_SIDED
                    MILESTONE -> Value.MILESTONE
                    LEADERBOARD -> Value.LEADERBOARD
                    AFFILIATE -> Value.AFFILIATE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    SINGLE_SIDED -> Known.SINGLE_SIDED
                    DOUBLE_SIDED -> Known.DOUBLE_SIDED
                    MILESTONE -> Known.MILESTONE
                    LEADERBOARD -> Known.LEADERBOARD
                    AFFILIATE -> Known.AFFILIATE
                    else -> throw GrowsurfInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    GrowsurfInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws GrowsurfInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * The starter icon shown for the reward, or `null` when `imageUrl` is your own image.
         * Participant pages draw this icon in your program's accent color. Also set `imageUrl` to
         * the icon's image so the iOS and Android SDKs can show it. Sending `imageUrl` without
         * `imageIconKey` clears it.
         */
        class ImageIconKey @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val GIFT_1 = of("GIFT_1")

                @JvmField val GIFT_2 = of("GIFT_2")

                @JvmField val GIFT_3 = of("GIFT_3")

                @JvmField val GIFT_4 = of("GIFT_4")

                @JvmField val GIFT_5 = of("GIFT_5")

                @JvmField val GIFT_6 = of("GIFT_6")

                @JvmField val GIFT_CARD = of("GIFT_CARD")

                @JvmField val CASH = of("CASH")

                @JvmField val COIN = of("COIN")

                @JvmField val CARD = of("CARD")

                @JvmField val STAR_1 = of("STAR_1")

                @JvmField val STAR_2 = of("STAR_2")

                @JvmField val STAR_3 = of("STAR_3")

                @JvmField val TROPHY = of("TROPHY")

                @JvmField val CROWN = of("CROWN")

                @JvmField val SEAL = of("SEAL")

                @JvmField val HEART_1 = of("HEART_1")

                @JvmField val HEART_2 = of("HEART_2")

                @JvmField val TAG = of("TAG")

                @JvmField val DIAMOND = of("DIAMOND")

                @JvmField val CONFETTI = of("CONFETTI")

                @JvmField val ROCKET = of("ROCKET")

                @JvmStatic fun of(value: String) = ImageIconKey(JsonField.of(value))
            }

            /** An enum containing [ImageIconKey]'s known values. */
            enum class Known {
                GIFT_1,
                GIFT_2,
                GIFT_3,
                GIFT_4,
                GIFT_5,
                GIFT_6,
                GIFT_CARD,
                CASH,
                COIN,
                CARD,
                STAR_1,
                STAR_2,
                STAR_3,
                TROPHY,
                CROWN,
                SEAL,
                HEART_1,
                HEART_2,
                TAG,
                DIAMOND,
                CONFETTI,
                ROCKET,
            }

            /**
             * An enum containing [ImageIconKey]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ImageIconKey] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                GIFT_1,
                GIFT_2,
                GIFT_3,
                GIFT_4,
                GIFT_5,
                GIFT_6,
                GIFT_CARD,
                CASH,
                COIN,
                CARD,
                STAR_1,
                STAR_2,
                STAR_3,
                TROPHY,
                CROWN,
                SEAL,
                HEART_1,
                HEART_2,
                TAG,
                DIAMOND,
                CONFETTI,
                ROCKET,
                /**
                 * An enum member indicating that [ImageIconKey] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    GIFT_1 -> Value.GIFT_1
                    GIFT_2 -> Value.GIFT_2
                    GIFT_3 -> Value.GIFT_3
                    GIFT_4 -> Value.GIFT_4
                    GIFT_5 -> Value.GIFT_5
                    GIFT_6 -> Value.GIFT_6
                    GIFT_CARD -> Value.GIFT_CARD
                    CASH -> Value.CASH
                    COIN -> Value.COIN
                    CARD -> Value.CARD
                    STAR_1 -> Value.STAR_1
                    STAR_2 -> Value.STAR_2
                    STAR_3 -> Value.STAR_3
                    TROPHY -> Value.TROPHY
                    CROWN -> Value.CROWN
                    SEAL -> Value.SEAL
                    HEART_1 -> Value.HEART_1
                    HEART_2 -> Value.HEART_2
                    TAG -> Value.TAG
                    DIAMOND -> Value.DIAMOND
                    CONFETTI -> Value.CONFETTI
                    ROCKET -> Value.ROCKET
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    GIFT_1 -> Known.GIFT_1
                    GIFT_2 -> Known.GIFT_2
                    GIFT_3 -> Known.GIFT_3
                    GIFT_4 -> Known.GIFT_4
                    GIFT_5 -> Known.GIFT_5
                    GIFT_6 -> Known.GIFT_6
                    GIFT_CARD -> Known.GIFT_CARD
                    CASH -> Known.CASH
                    COIN -> Known.COIN
                    CARD -> Known.CARD
                    STAR_1 -> Known.STAR_1
                    STAR_2 -> Known.STAR_2
                    STAR_3 -> Known.STAR_3
                    TROPHY -> Known.TROPHY
                    CROWN -> Known.CROWN
                    SEAL -> Known.SEAL
                    HEART_1 -> Known.HEART_1
                    HEART_2 -> Known.HEART_2
                    TAG -> Known.TAG
                    DIAMOND -> Known.DIAMOND
                    CONFETTI -> Known.CONFETTI
                    ROCKET -> Known.ROCKET
                    else -> throw GrowsurfInvalidDataException("Unknown ImageIconKey: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    GrowsurfInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws GrowsurfInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): ImageIconKey = apply {
                if (validated) {
                    return@apply
                }

                known()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ImageIconKey && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The window over which `limit` applies. */
        class LimitDuration @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val IN_TOTAL = of("IN_TOTAL")

                @JvmField val PER_MONTH = of("PER_MONTH")

                @JvmField val PER_YEAR = of("PER_YEAR")

                @JvmStatic fun of(value: String) = LimitDuration(JsonField.of(value))
            }

            /** An enum containing [LimitDuration]'s known values. */
            enum class Known {
                IN_TOTAL,
                PER_MONTH,
                PER_YEAR,
            }

            /**
             * An enum containing [LimitDuration]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [LimitDuration] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                IN_TOTAL,
                PER_MONTH,
                PER_YEAR,
                /**
                 * An enum member indicating that [LimitDuration] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    IN_TOTAL -> Value.IN_TOTAL
                    PER_MONTH -> Value.PER_MONTH
                    PER_YEAR -> Value.PER_YEAR
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    IN_TOTAL -> Known.IN_TOTAL
                    PER_MONTH -> Known.PER_MONTH
                    PER_YEAR -> Known.PER_YEAR
                    else -> throw GrowsurfInvalidDataException("Unknown LimitDuration: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws GrowsurfInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    GrowsurfInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws GrowsurfInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): LimitDuration = apply {
                if (validated) {
                    return@apply
                }

                known()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is LimitDuration && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Custom key/value metadata (single-level; values are stored as strings).
         *
         * For `DOUBLE_SIDED` rewards in referral programs, `rewardAmount` is the referrer’s amount
         * and `referredRewardAmount` is the friend’s amount. If `referredRewardAmount` is absent,
         * both use `rewardAmount`. New or changed positive numeric amounts must use whole units for
         * currencies without decimals, such as JPY, and no more than two decimal places for other
         * currencies, including USD and KWD. Excess precision is rejected rather than rounded,
         * including when you clone a program. Existing unchanged amounts and earned rewards keep
         * their saved values.
         */
        class Metadata
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Metadata]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Metadata]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(metadata: Metadata) = apply {
                    additionalProperties = metadata.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Metadata].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Metadata = Metadata(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws GrowsurfInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Metadata = apply {
                if (validated) {
                    return@apply
                }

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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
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

                return other is Metadata && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CampaignCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
