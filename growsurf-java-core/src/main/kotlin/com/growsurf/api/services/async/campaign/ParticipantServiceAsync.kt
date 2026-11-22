// File generated from our OpenAPI spec by Stainless.

package com.growsurf.api.services.async.campaign

import com.growsurf.api.core.ClientOptions
import com.growsurf.api.core.RequestOptions
import com.growsurf.api.core.http.HttpResponseFor
import com.growsurf.api.models.campaign.ParticipantCommissionList
import com.growsurf.api.models.campaign.ParticipantPayoutList
import com.growsurf.api.models.campaign.ReferralList
import com.growsurf.api.models.campaign.participant.Participant
import com.growsurf.api.models.campaign.participant.ParticipantActivityLogsResponse
import com.growsurf.api.models.campaign.participant.ParticipantAddParams
import com.growsurf.api.models.campaign.participant.ParticipantAnalyticsResponse
import com.growsurf.api.models.campaign.participant.ParticipantBulkDeleteParams
import com.growsurf.api.models.campaign.participant.ParticipantBulkDeleteResponse
import com.growsurf.api.models.campaign.participant.ParticipantBulkMoveParams
import com.growsurf.api.models.campaign.participant.ParticipantBulkMoveResponse
import com.growsurf.api.models.campaign.participant.ParticipantCancelDelayedReferralParams
import com.growsurf.api.models.campaign.participant.ParticipantCancelDelayedReferralResponse
import com.growsurf.api.models.campaign.participant.ParticipantDeleteParams
import com.growsurf.api.models.campaign.participant.ParticipantDeleteResponse
import com.growsurf.api.models.campaign.participant.ParticipantEmailParams
import com.growsurf.api.models.campaign.participant.ParticipantEmailResponse
import com.growsurf.api.models.campaign.participant.ParticipantGetPayoutDestinationParams
import com.growsurf.api.models.campaign.participant.ParticipantGetPayoutDestinationResponse
import com.growsurf.api.models.campaign.participant.ParticipantListActivityLogsParams
import com.growsurf.api.models.campaign.participant.ParticipantListCommissionsParams
import com.growsurf.api.models.campaign.participant.ParticipantListPayoutsParams
import com.growsurf.api.models.campaign.participant.ParticipantListReferralsParams
import com.growsurf.api.models.campaign.participant.ParticipantListRewardsParams
import com.growsurf.api.models.campaign.participant.ParticipantListRewardsResponse
import com.growsurf.api.models.campaign.participant.ParticipantRecordTransactionParams
import com.growsurf.api.models.campaign.participant.ParticipantRecordTransactionResponse
import com.growsurf.api.models.campaign.participant.ParticipantRefundTransactionParams
import com.growsurf.api.models.campaign.participant.ParticipantRefundTransactionResponse
import com.growsurf.api.models.campaign.participant.ParticipantRequestPayoutDestinationConfirmationParams
import com.growsurf.api.models.campaign.participant.ParticipantRequestPayoutDestinationConfirmationResponse
import com.growsurf.api.models.campaign.participant.ParticipantRetrieveAnalyticsParams
import com.growsurf.api.models.campaign.participant.ParticipantRetrieveParams
import com.growsurf.api.models.campaign.participant.ParticipantSendInvitesParams
import com.growsurf.api.models.campaign.participant.ParticipantSendInvitesResponse
import com.growsurf.api.models.campaign.participant.ParticipantTriggerReferralParams
import com.growsurf.api.models.campaign.participant.ParticipantTriggerReferralResponse
import com.growsurf.api.models.campaign.participant.ParticipantUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ParticipantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ParticipantServiceAsync

    /** Retrieves a single participant by GrowSurf participant ID or email address. */
    fun retrieve(
        participantIdOrEmail: String,
        params: ParticipantRetrieveParams,
    ): CompletableFuture<Participant> =
        retrieve(participantIdOrEmail, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        participantIdOrEmail: String,
        params: ParticipantRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant> =
        retrieve(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see retrieve */
    fun retrieve(params: ParticipantRetrieveParams): CompletableFuture<Participant> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ParticipantRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant>

    /**
     * Updates a participant by GrowSurf participant ID or email address. For affiliate programs,
     * set `affiliateStatus` to `APPROVED`, `SUSPENDED`, or `BANNED`. `APPROVED` enrolls the
     * participant as an affiliate. `SUSPENDED` and `BANNED` require an existing affiliate. This
     * endpoint does not accept `isAffiliate`, and affiliate enrollment cannot be removed through
     * REST.
     */
    fun update(
        participantIdOrEmail: String,
        params: ParticipantUpdateParams,
    ): CompletableFuture<Participant> = update(participantIdOrEmail, params, RequestOptions.none())

    /** @see update */
    fun update(
        participantIdOrEmail: String,
        params: ParticipantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant> =
        update(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see update */
    fun update(params: ParticipantUpdateParams): CompletableFuture<Participant> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ParticipantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant>

    /**
     * Removes participant access immediately by GrowSurf participant ID or email address. Related
     * record cleanup completes automatically. Do not repeat a successful deletion to finish
     * cleanup. A `202` response includes pending analytics erasure details.
     */
    fun delete(
        participantIdOrEmail: String,
        params: ParticipantDeleteParams,
    ): CompletableFuture<ParticipantDeleteResponse> =
        delete(participantIdOrEmail, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        participantIdOrEmail: String,
        params: ParticipantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantDeleteResponse> =
        delete(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see delete */
    fun delete(params: ParticipantDeleteParams): CompletableFuture<ParticipantDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ParticipantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantDeleteResponse>

    /**
     * Deletes a list of participants from a program in one request. Each entry in `participants` is
     * a GrowSurf participant ID or an email address (mixed lists are allowed). Up to `200` entries
     * per request — chunk larger lists across multiple calls. The response reports a per-row
     * `status` for every submitted entry, so a `200` can include rows that were `NOT_FOUND` or
     * failed. Deletion is permanent. Successful rows lose participant access immediately; related
     * record cleanup completes automatically, subject to required financial record retention. A
     * `202` response also includes `analyticsErasure` when analytics erasure is pending.
     */
    fun bulkDelete(
        id: String,
        params: ParticipantBulkDeleteParams,
    ): CompletableFuture<ParticipantBulkDeleteResponse> =
        bulkDelete(id, params, RequestOptions.none())

    /** @see bulkDelete */
    fun bulkDelete(
        id: String,
        params: ParticipantBulkDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantBulkDeleteResponse> =
        bulkDelete(params.toBuilder().id(id).build(), requestOptions)

    /** @see bulkDelete */
    fun bulkDelete(
        params: ParticipantBulkDeleteParams
    ): CompletableFuture<ParticipantBulkDeleteResponse> = bulkDelete(params, RequestOptions.none())

    /** @see bulkDelete */
    fun bulkDelete(
        params: ParticipantBulkDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantBulkDeleteResponse>

    /**
     * Moves a list of participants to a group, or to Default with `groupId: null`. Each entry in
     * `participants` is a GrowSurf participant ID or an email address (mixed lists are allowed). Up
     * to `200` entries per request. The response reports a per-row `status` for every submitted
     * entry. All found participants move together: if the move fails, no one moves. A move is a
     * manual placement, so the group's email and domain rules do not override it later. A move
     * applies to new referrals only. An ID that is not a group in this program returns `400`.
     */
    fun bulkMove(
        id: String,
        params: ParticipantBulkMoveParams,
    ): CompletableFuture<ParticipantBulkMoveResponse> = bulkMove(id, params, RequestOptions.none())

    /** @see bulkMove */
    fun bulkMove(
        id: String,
        params: ParticipantBulkMoveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantBulkMoveResponse> =
        bulkMove(params.toBuilder().id(id).build(), requestOptions)

    /** @see bulkMove */
    fun bulkMove(
        params: ParticipantBulkMoveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantBulkMoveResponse>

    /**
     * Adds a new participant to the program. If the email already exists, the existing participant
     * is returned unchanged. One exception: if that participant claimed an offer in the Claim Offer
     * Popup and the signup is not complete yet, this call completes the signup with the original
     * referrer and saves any non-blank `firstName`, `lastName`, and `metadata` you send. For
     * affiliate programs, set `isAffiliate` to `true` to enroll a new participant as an approved
     * affiliate or `false` to create a non-affiliate. If you omit `isAffiliate`, a valid
     * `referredBy` creates a referred non-affiliate; without a valid referrer, the new participant
     * is enrolled as an approved affiliate. You can send a valid `referredBy` with `isAffiliate:
     * true` to keep the referral attribution and enroll the participant as an affiliate. A new
     * participant with a valid `referredBy` counts as a referred signup. When the program's
     * `referralTrigger` is `CUSTOM`, that signup can earn Lead-event rewards and commissions for
     * the referrer, the same as a signup through the public client or mobile flow.
     */
    fun add(id: String, params: ParticipantAddParams): CompletableFuture<Participant> =
        add(id, params, RequestOptions.none())

    /** @see add */
    fun add(
        id: String,
        params: ParticipantAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant> = add(params.toBuilder().id(id).build(), requestOptions)

    /** @see add */
    fun add(params: ParticipantAddParams): CompletableFuture<Participant> =
        add(params, RequestOptions.none())

    /** @see add */
    fun add(
        params: ParticipantAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Participant>

    /**
     * **Affiliate programs only.** Retrieves a paged list of commissions earned by a participant.
     */
    fun listCommissions(
        participantIdOrEmail: String,
        params: ParticipantListCommissionsParams,
    ): CompletableFuture<ParticipantCommissionList> =
        listCommissions(participantIdOrEmail, params, RequestOptions.none())

    /** @see listCommissions */
    fun listCommissions(
        participantIdOrEmail: String,
        params: ParticipantListCommissionsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantCommissionList> =
        listCommissions(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see listCommissions */
    fun listCommissions(
        params: ParticipantListCommissionsParams
    ): CompletableFuture<ParticipantCommissionList> = listCommissions(params, RequestOptions.none())

    /** @see listCommissions */
    fun listCommissions(
        params: ParticipantListCommissionsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantCommissionList>

    /**
     * **Affiliate programs only.** Retrieves a paged list of payouts that belong to a participant.
     */
    fun listPayouts(
        participantIdOrEmail: String,
        params: ParticipantListPayoutsParams,
    ): CompletableFuture<ParticipantPayoutList> =
        listPayouts(participantIdOrEmail, params, RequestOptions.none())

    /** @see listPayouts */
    fun listPayouts(
        participantIdOrEmail: String,
        params: ParticipantListPayoutsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantPayoutList> =
        listPayouts(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see listPayouts */
    fun listPayouts(
        params: ParticipantListPayoutsParams
    ): CompletableFuture<ParticipantPayoutList> = listPayouts(params, RequestOptions.none())

    /** @see listPayouts */
    fun listPayouts(
        params: ParticipantListPayoutsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantPayoutList>

    /** Retrieves referrals and email invites made by a participant. */
    fun listReferrals(
        participantIdOrEmail: String,
        params: ParticipantListReferralsParams,
    ): CompletableFuture<ReferralList> =
        listReferrals(participantIdOrEmail, params, RequestOptions.none())

    /** @see listReferrals */
    fun listReferrals(
        participantIdOrEmail: String,
        params: ParticipantListReferralsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReferralList> =
        listReferrals(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see listReferrals */
    fun listReferrals(params: ParticipantListReferralsParams): CompletableFuture<ReferralList> =
        listReferrals(params, RequestOptions.none())

    /** @see listReferrals */
    fun listReferrals(
        params: ParticipantListReferralsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReferralList>

    /** Retrieves a paged list of rewards earned by a participant. */
    fun listRewards(
        participantIdOrEmail: String,
        params: ParticipantListRewardsParams,
    ): CompletableFuture<ParticipantListRewardsResponse> =
        listRewards(participantIdOrEmail, params, RequestOptions.none())

    /** @see listRewards */
    fun listRewards(
        participantIdOrEmail: String,
        params: ParticipantListRewardsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantListRewardsResponse> =
        listRewards(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see listRewards */
    fun listRewards(
        params: ParticipantListRewardsParams
    ): CompletableFuture<ParticipantListRewardsResponse> =
        listRewards(params, RequestOptions.none())

    /** @see listRewards */
    fun listRewards(
        params: ParticipantListRewardsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantListRewardsResponse>

    /**
     * **Affiliate programs only.** Records a sale made by a referred customer and generates
     * affiliate commissions for their referrer when applicable. Requires at least one transaction
     * identifier (externalId, transactionId, orderId, paymentId, invoiceId, paymentIntentId, or
     * chargeId) so repeated requests can be de-duplicated — without one, a resent sale would create
     * a second commission. Reuse the same identifier(s) when refunding.
     */
    fun recordTransaction(
        participantIdOrEmail: String,
        params: ParticipantRecordTransactionParams,
    ): CompletableFuture<ParticipantRecordTransactionResponse> =
        recordTransaction(participantIdOrEmail, params, RequestOptions.none())

    /** @see recordTransaction */
    fun recordTransaction(
        participantIdOrEmail: String,
        params: ParticipantRecordTransactionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRecordTransactionResponse> =
        recordTransaction(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see recordTransaction */
    fun recordTransaction(
        params: ParticipantRecordTransactionParams
    ): CompletableFuture<ParticipantRecordTransactionResponse> =
        recordTransaction(params, RequestOptions.none())

    /** @see recordTransaction */
    fun recordTransaction(
        params: ParticipantRecordTransactionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRecordTransactionResponse>

    /**
     * **Affiliate programs only.** Records an amendment (refund, partial refund, refund
     * cancellation, or chargeback) against a previously recorded transaction and reverses or
     * adjusts the referrer's commission. The inverse of Record Affiliate Transaction. Identify the
     * original transaction with the same identifier(s) you sent when recording it. Commissions
     * already paid out to the affiliate are not clawed back. The amendment still updates the sale
     * revenue used in program reporting; full refunds and chargebacks also update tax reporting.
     */
    fun refundTransaction(
        participantIdOrEmail: String,
        params: ParticipantRefundTransactionParams,
    ): CompletableFuture<ParticipantRefundTransactionResponse> =
        refundTransaction(participantIdOrEmail, params, RequestOptions.none())

    /** @see refundTransaction */
    fun refundTransaction(
        participantIdOrEmail: String,
        params: ParticipantRefundTransactionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRefundTransactionResponse> =
        refundTransaction(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see refundTransaction */
    fun refundTransaction(
        params: ParticipantRefundTransactionParams
    ): CompletableFuture<ParticipantRefundTransactionResponse> =
        refundTransaction(params, RequestOptions.none())

    /** @see refundTransaction */
    fun refundTransaction(
        params: ParticipantRefundTransactionParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRefundTransactionResponse>

    /**
     * Sends email invites on behalf of a participant to a list of email addresses. Sending invites
     * via the API requires a **verified custom email domain** on the program. Until one is
     * verified, it returns `success: false`.
     */
    fun sendInvites(
        participantIdOrEmail: String,
        params: ParticipantSendInvitesParams,
    ): CompletableFuture<ParticipantSendInvitesResponse> =
        sendInvites(participantIdOrEmail, params, RequestOptions.none())

    /** @see sendInvites */
    fun sendInvites(
        participantIdOrEmail: String,
        params: ParticipantSendInvitesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantSendInvitesResponse> =
        sendInvites(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see sendInvites */
    fun sendInvites(
        params: ParticipantSendInvitesParams
    ): CompletableFuture<ParticipantSendInvitesResponse> =
        sendInvites(params, RequestOptions.none())

    /** @see sendInvites */
    fun sendInvites(
        params: ParticipantSendInvitesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantSendInvitesResponse>

    /**
     * Triggers referral credit for an existing referred participant by GrowSurf participant ID or
     * email address. Optionally pass `delayInDays` to hold the credit for a number of days before
     * it is awarded (for example, to cover your own refund window). A delayed trigger can be
     * cancelled before it is awarded with the Cancel delayed referral trigger request (DELETE on
     * this same path).
     */
    fun triggerReferral(
        participantIdOrEmail: String,
        params: ParticipantTriggerReferralParams,
    ): CompletableFuture<ParticipantTriggerReferralResponse> =
        triggerReferral(participantIdOrEmail, params, RequestOptions.none())

    /** @see triggerReferral */
    fun triggerReferral(
        participantIdOrEmail: String,
        params: ParticipantTriggerReferralParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantTriggerReferralResponse> =
        triggerReferral(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see triggerReferral */
    fun triggerReferral(
        params: ParticipantTriggerReferralParams
    ): CompletableFuture<ParticipantTriggerReferralResponse> =
        triggerReferral(params, RequestOptions.none())

    /** @see triggerReferral */
    fun triggerReferral(
        params: ParticipantTriggerReferralParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantTriggerReferralResponse>

    /**
     * Cancels a pending delayed referral trigger for a participant (the companion to a delayed
     * Trigger referral request). Use this to undo a scheduled referral credit before it is awarded,
     * for example when a refund occurs inside your refund window. If the participant has no pending
     * delayed trigger, `success` is returned as `false`.
     */
    fun cancelDelayedReferral(
        participantIdOrEmail: String,
        params: ParticipantCancelDelayedReferralParams,
    ): CompletableFuture<ParticipantCancelDelayedReferralResponse> =
        cancelDelayedReferral(participantIdOrEmail, params, RequestOptions.none())

    /** @see cancelDelayedReferral */
    fun cancelDelayedReferral(
        participantIdOrEmail: String,
        params: ParticipantCancelDelayedReferralParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantCancelDelayedReferralResponse> =
        cancelDelayedReferral(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see cancelDelayedReferral */
    fun cancelDelayedReferral(
        params: ParticipantCancelDelayedReferralParams
    ): CompletableFuture<ParticipantCancelDelayedReferralResponse> =
        cancelDelayedReferral(params, RequestOptions.none())

    /** @see cancelDelayedReferral */
    fun cancelDelayedReferral(
        params: ParticipantCancelDelayedReferralParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantCancelDelayedReferralResponse>

    /**
     * Sends an email to a participant. Provide EITHER `emailType` to trigger one of the program's
     * configured email templates, OR `subject` + `body` for a free-form email. Free-form emails are
     * sent with the same compliance handling (company name, postal address, and an unsubscribe link
     * are added automatically, and unsubscribed participants are suppressed). Sending requires the
     * team to be verified by GrowSurf. Requires a **verified custom email domain** on the program
     * (which can be completed in *Program Editor > 3. Emails > Email Settings*). Returns `400`
     * until one is verified. Returns `400` while the program's emails are paused because too
     * many emails bounced or were marked as spam. Goal, winner, commission, and payout emails
     * still send. Resume emails in *Program Editor > 3. Emails*. The email is accepted for
     * delivery.
     * `welcomeNonReferred` can only be sent to advocates or approved, enrolled affiliates in a
     * program that has not ended. Returns `400` for other recipients.
     */
    fun email(
        participantIdOrEmail: String,
        params: ParticipantEmailParams,
    ): CompletableFuture<ParticipantEmailResponse> =
        email(participantIdOrEmail, params, RequestOptions.none())

    /** @see email */
    fun email(
        participantIdOrEmail: String,
        params: ParticipantEmailParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantEmailResponse> =
        email(params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(), requestOptions)

    /** @see email */
    fun email(params: ParticipantEmailParams): CompletableFuture<ParticipantEmailResponse> =
        email(params, RequestOptions.none())

    /** @see email */
    fun email(
        params: ParticipantEmailParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantEmailResponse>

    /** Returns a participant's activity logs, most recent first (offset/limit paginated). */
    fun listActivityLogs(
        participantIdOrEmail: String,
        params: ParticipantListActivityLogsParams,
    ): CompletableFuture<ParticipantActivityLogsResponse> =
        listActivityLogs(participantIdOrEmail, params, RequestOptions.none())

    /** @see listActivityLogs */
    fun listActivityLogs(
        participantIdOrEmail: String,
        params: ParticipantListActivityLogsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantActivityLogsResponse> =
        listActivityLogs(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see listActivityLogs */
    fun listActivityLogs(
        params: ParticipantListActivityLogsParams
    ): CompletableFuture<ParticipantActivityLogsResponse> =
        listActivityLogs(params, RequestOptions.none())

    /** @see listActivityLogs */
    fun listActivityLogs(
        params: ParticipantListActivityLogsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantActivityLogsResponse>

    /**
     * Retrieves analytics for a single participant — all-time engagement counters, leaderboard
     * ranks, and per-channel share counts (plus affiliate revenue, commission, and payout metrics
     * for affiliate programs). Pass `include=email` for `sent` (accepted for delivery),
     * `delivered`, `opened`, `clicked`, `bounced`, and `spamComplaints` metrics attributed to this
     * participant, including invitations they sent. Use `include=email,series` to include the same
     * counts in each UTC series bucket. Use `include=activation` for covered cohort and
     * first-milestone values. Add `series` to include covered portal views and share actions in
     * each bucket. `days`, `startDate`, and `endDate` do not filter the top-level `analytics`,
     * `ranks`, `shareCount`, or `activation` values.
     */
    fun retrieveAnalytics(
        participantIdOrEmail: String,
        params: ParticipantRetrieveAnalyticsParams,
    ): CompletableFuture<ParticipantAnalyticsResponse> =
        retrieveAnalytics(participantIdOrEmail, params, RequestOptions.none())

    /** @see retrieveAnalytics */
    fun retrieveAnalytics(
        participantIdOrEmail: String,
        params: ParticipantRetrieveAnalyticsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantAnalyticsResponse> =
        retrieveAnalytics(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see retrieveAnalytics */
    fun retrieveAnalytics(
        params: ParticipantRetrieveAnalyticsParams
    ): CompletableFuture<ParticipantAnalyticsResponse> =
        retrieveAnalytics(params, RequestOptions.none())

    /** @see retrieveAnalytics */
    fun retrieveAnalytics(
        params: ParticipantRetrieveAnalyticsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantAnalyticsResponse>

    /**
     * Returns a participant's payout-destination status across every payout provider enabled for
     * the program (PayPal and/or Wise). For each provider it reports the current status, the
     * confirmed claim email, the legal recipient type, and — when a delivery bounced or a recipient
     * was invalidated — the repair reason. `activeProvider` is the provider that currently gets
     * paid, or `null` until the participant confirms one.
     */
    fun getPayoutDestination(
        participantIdOrEmail: String,
        params: ParticipantGetPayoutDestinationParams,
    ): CompletableFuture<ParticipantGetPayoutDestinationResponse> =
        getPayoutDestination(participantIdOrEmail, params, RequestOptions.none())

    /** @see getPayoutDestination */
    fun getPayoutDestination(
        participantIdOrEmail: String,
        params: ParticipantGetPayoutDestinationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantGetPayoutDestinationResponse> =
        getPayoutDestination(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see getPayoutDestination */
    fun getPayoutDestination(
        params: ParticipantGetPayoutDestinationParams
    ): CompletableFuture<ParticipantGetPayoutDestinationResponse> =
        getPayoutDestination(params, RequestOptions.none())

    /** @see getPayoutDestination */
    fun getPayoutDestination(
        params: ParticipantGetPayoutDestinationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantGetPayoutDestinationResponse>

    /**
     * Sends the participant a one-time link to confirm their payout destination for the chosen
     * provider. Only the participant can open the link and confirm — this endpoint just triggers
     * the message. The provider must be enabled for the program.
     */
    fun requestPayoutDestinationConfirmation(
        participantIdOrEmail: String,
        params: ParticipantRequestPayoutDestinationConfirmationParams,
    ): CompletableFuture<ParticipantRequestPayoutDestinationConfirmationResponse> =
        requestPayoutDestinationConfirmation(participantIdOrEmail, params, RequestOptions.none())

    /** @see requestPayoutDestinationConfirmation */
    fun requestPayoutDestinationConfirmation(
        participantIdOrEmail: String,
        params: ParticipantRequestPayoutDestinationConfirmationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRequestPayoutDestinationConfirmationResponse> =
        requestPayoutDestinationConfirmation(
            params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
            requestOptions,
        )

    /** @see requestPayoutDestinationConfirmation */
    fun requestPayoutDestinationConfirmation(
        params: ParticipantRequestPayoutDestinationConfirmationParams
    ): CompletableFuture<ParticipantRequestPayoutDestinationConfirmationResponse> =
        requestPayoutDestinationConfirmation(params, RequestOptions.none())

    /** @see requestPayoutDestinationConfirmation */
    fun requestPayoutDestinationConfirmation(
        params: ParticipantRequestPayoutDestinationConfirmationParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ParticipantRequestPayoutDestinationConfirmationResponse>

    /**
     * A view of [ParticipantServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ParticipantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /campaign/{id}/participant/{participantIdOrEmail}`,
         * but is otherwise the same as [ParticipantServiceAsync.retrieve].
         */
        fun retrieve(
            participantIdOrEmail: String,
            params: ParticipantRetrieveParams,
        ): CompletableFuture<HttpResponseFor<Participant>> =
            retrieve(participantIdOrEmail, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            participantIdOrEmail: String,
            params: ParticipantRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>> =
            retrieve(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see retrieve */
        fun retrieve(
            params: ParticipantRetrieveParams
        ): CompletableFuture<HttpResponseFor<Participant>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ParticipantRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>>

        /**
         * Returns a raw HTTP response for `post /campaign/{id}/participant/{participantIdOrEmail}`,
         * but is otherwise the same as [ParticipantServiceAsync.update].
         */
        fun update(
            participantIdOrEmail: String,
            params: ParticipantUpdateParams,
        ): CompletableFuture<HttpResponseFor<Participant>> =
            update(participantIdOrEmail, params, RequestOptions.none())

        /** @see update */
        fun update(
            participantIdOrEmail: String,
            params: ParticipantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>> =
            update(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see update */
        fun update(
            params: ParticipantUpdateParams
        ): CompletableFuture<HttpResponseFor<Participant>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ParticipantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>>

        /**
         * Returns a raw HTTP response for `delete
         * /campaign/{id}/participant/{participantIdOrEmail}`, but is otherwise the same as
         * [ParticipantServiceAsync.delete].
         */
        fun delete(
            participantIdOrEmail: String,
            params: ParticipantDeleteParams,
        ): CompletableFuture<HttpResponseFor<ParticipantDeleteResponse>> =
            delete(participantIdOrEmail, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            participantIdOrEmail: String,
            params: ParticipantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantDeleteResponse>> =
            delete(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see delete */
        fun delete(
            params: ParticipantDeleteParams
        ): CompletableFuture<HttpResponseFor<ParticipantDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ParticipantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantDeleteResponse>>

        /**
         * Returns a raw HTTP response for `post /campaign/{id}/participants/bulk-delete`, but is
         * otherwise the same as [ParticipantServiceAsync.bulkDelete].
         */
        fun bulkDelete(
            id: String,
            params: ParticipantBulkDeleteParams,
        ): CompletableFuture<HttpResponseFor<ParticipantBulkDeleteResponse>> =
            bulkDelete(id, params, RequestOptions.none())

        /** @see bulkDelete */
        fun bulkDelete(
            id: String,
            params: ParticipantBulkDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantBulkDeleteResponse>> =
            bulkDelete(params.toBuilder().id(id).build(), requestOptions)

        /** @see bulkDelete */
        fun bulkDelete(
            params: ParticipantBulkDeleteParams
        ): CompletableFuture<HttpResponseFor<ParticipantBulkDeleteResponse>> =
            bulkDelete(params, RequestOptions.none())

        /** @see bulkDelete */
        fun bulkDelete(
            params: ParticipantBulkDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantBulkDeleteResponse>>

        /**
         * Returns a raw HTTP response for `post /campaign/{id}/participants/bulk-move`, but is
         * otherwise the same as [ParticipantServiceAsync.bulkMove].
         */
        fun bulkMove(
            params: ParticipantBulkMoveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantBulkMoveResponse>>

        /**
         * Returns a raw HTTP response for `post /campaign/{id}/participant`, but is otherwise the
         * same as [ParticipantServiceAsync.add].
         */
        fun add(
            id: String,
            params: ParticipantAddParams,
        ): CompletableFuture<HttpResponseFor<Participant>> = add(id, params, RequestOptions.none())

        /** @see add */
        fun add(
            id: String,
            params: ParticipantAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>> =
            add(params.toBuilder().id(id).build(), requestOptions)

        /** @see add */
        fun add(params: ParticipantAddParams): CompletableFuture<HttpResponseFor<Participant>> =
            add(params, RequestOptions.none())

        /** @see add */
        fun add(
            params: ParticipantAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Participant>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/commissions`, but is otherwise the same
         * as [ParticipantServiceAsync.listCommissions].
         */
        fun listCommissions(
            participantIdOrEmail: String,
            params: ParticipantListCommissionsParams,
        ): CompletableFuture<HttpResponseFor<ParticipantCommissionList>> =
            listCommissions(participantIdOrEmail, params, RequestOptions.none())

        /** @see listCommissions */
        fun listCommissions(
            participantIdOrEmail: String,
            params: ParticipantListCommissionsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantCommissionList>> =
            listCommissions(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see listCommissions */
        fun listCommissions(
            params: ParticipantListCommissionsParams
        ): CompletableFuture<HttpResponseFor<ParticipantCommissionList>> =
            listCommissions(params, RequestOptions.none())

        /** @see listCommissions */
        fun listCommissions(
            params: ParticipantListCommissionsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantCommissionList>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/payouts`, but is otherwise the same as
         * [ParticipantServiceAsync.listPayouts].
         */
        fun listPayouts(
            participantIdOrEmail: String,
            params: ParticipantListPayoutsParams,
        ): CompletableFuture<HttpResponseFor<ParticipantPayoutList>> =
            listPayouts(participantIdOrEmail, params, RequestOptions.none())

        /** @see listPayouts */
        fun listPayouts(
            participantIdOrEmail: String,
            params: ParticipantListPayoutsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantPayoutList>> =
            listPayouts(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see listPayouts */
        fun listPayouts(
            params: ParticipantListPayoutsParams
        ): CompletableFuture<HttpResponseFor<ParticipantPayoutList>> =
            listPayouts(params, RequestOptions.none())

        /** @see listPayouts */
        fun listPayouts(
            params: ParticipantListPayoutsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantPayoutList>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/referrals`, but is otherwise the same
         * as [ParticipantServiceAsync.listReferrals].
         */
        fun listReferrals(
            participantIdOrEmail: String,
            params: ParticipantListReferralsParams,
        ): CompletableFuture<HttpResponseFor<ReferralList>> =
            listReferrals(participantIdOrEmail, params, RequestOptions.none())

        /** @see listReferrals */
        fun listReferrals(
            participantIdOrEmail: String,
            params: ParticipantListReferralsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReferralList>> =
            listReferrals(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see listReferrals */
        fun listReferrals(
            params: ParticipantListReferralsParams
        ): CompletableFuture<HttpResponseFor<ReferralList>> =
            listReferrals(params, RequestOptions.none())

        /** @see listReferrals */
        fun listReferrals(
            params: ParticipantListReferralsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReferralList>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/rewards`, but is otherwise the same as
         * [ParticipantServiceAsync.listRewards].
         */
        fun listRewards(
            participantIdOrEmail: String,
            params: ParticipantListRewardsParams,
        ): CompletableFuture<HttpResponseFor<ParticipantListRewardsResponse>> =
            listRewards(participantIdOrEmail, params, RequestOptions.none())

        /** @see listRewards */
        fun listRewards(
            participantIdOrEmail: String,
            params: ParticipantListRewardsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantListRewardsResponse>> =
            listRewards(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see listRewards */
        fun listRewards(
            params: ParticipantListRewardsParams
        ): CompletableFuture<HttpResponseFor<ParticipantListRewardsResponse>> =
            listRewards(params, RequestOptions.none())

        /** @see listRewards */
        fun listRewards(
            params: ParticipantListRewardsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantListRewardsResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/transaction`, but is otherwise the same
         * as [ParticipantServiceAsync.recordTransaction].
         */
        fun recordTransaction(
            participantIdOrEmail: String,
            params: ParticipantRecordTransactionParams,
        ): CompletableFuture<HttpResponseFor<ParticipantRecordTransactionResponse>> =
            recordTransaction(participantIdOrEmail, params, RequestOptions.none())

        /** @see recordTransaction */
        fun recordTransaction(
            participantIdOrEmail: String,
            params: ParticipantRecordTransactionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantRecordTransactionResponse>> =
            recordTransaction(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see recordTransaction */
        fun recordTransaction(
            params: ParticipantRecordTransactionParams
        ): CompletableFuture<HttpResponseFor<ParticipantRecordTransactionResponse>> =
            recordTransaction(params, RequestOptions.none())

        /** @see recordTransaction */
        fun recordTransaction(
            params: ParticipantRecordTransactionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantRecordTransactionResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/transaction/refund`, but is otherwise
         * the same as [ParticipantServiceAsync.refundTransaction].
         */
        fun refundTransaction(
            participantIdOrEmail: String,
            params: ParticipantRefundTransactionParams,
        ): CompletableFuture<HttpResponseFor<ParticipantRefundTransactionResponse>> =
            refundTransaction(participantIdOrEmail, params, RequestOptions.none())

        /** @see refundTransaction */
        fun refundTransaction(
            participantIdOrEmail: String,
            params: ParticipantRefundTransactionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantRefundTransactionResponse>> =
            refundTransaction(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see refundTransaction */
        fun refundTransaction(
            params: ParticipantRefundTransactionParams
        ): CompletableFuture<HttpResponseFor<ParticipantRefundTransactionResponse>> =
            refundTransaction(params, RequestOptions.none())

        /** @see refundTransaction */
        fun refundTransaction(
            params: ParticipantRefundTransactionParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantRefundTransactionResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/invites`, but is otherwise the same as
         * [ParticipantServiceAsync.sendInvites].
         */
        fun sendInvites(
            participantIdOrEmail: String,
            params: ParticipantSendInvitesParams,
        ): CompletableFuture<HttpResponseFor<ParticipantSendInvitesResponse>> =
            sendInvites(participantIdOrEmail, params, RequestOptions.none())

        /** @see sendInvites */
        fun sendInvites(
            participantIdOrEmail: String,
            params: ParticipantSendInvitesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantSendInvitesResponse>> =
            sendInvites(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see sendInvites */
        fun sendInvites(
            params: ParticipantSendInvitesParams
        ): CompletableFuture<HttpResponseFor<ParticipantSendInvitesResponse>> =
            sendInvites(params, RequestOptions.none())

        /** @see sendInvites */
        fun sendInvites(
            params: ParticipantSendInvitesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantSendInvitesResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/ref`, but is otherwise the same as
         * [ParticipantServiceAsync.triggerReferral].
         */
        fun triggerReferral(
            participantIdOrEmail: String,
            params: ParticipantTriggerReferralParams,
        ): CompletableFuture<HttpResponseFor<ParticipantTriggerReferralResponse>> =
            triggerReferral(participantIdOrEmail, params, RequestOptions.none())

        /** @see triggerReferral */
        fun triggerReferral(
            participantIdOrEmail: String,
            params: ParticipantTriggerReferralParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantTriggerReferralResponse>> =
            triggerReferral(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see triggerReferral */
        fun triggerReferral(
            params: ParticipantTriggerReferralParams
        ): CompletableFuture<HttpResponseFor<ParticipantTriggerReferralResponse>> =
            triggerReferral(params, RequestOptions.none())

        /** @see triggerReferral */
        fun triggerReferral(
            params: ParticipantTriggerReferralParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantTriggerReferralResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /campaign/{id}/participant/{participantIdOrEmail}/ref`, but is otherwise the same as
         * [ParticipantServiceAsync.cancelDelayedReferral].
         */
        fun cancelDelayedReferral(
            participantIdOrEmail: String,
            params: ParticipantCancelDelayedReferralParams,
        ): CompletableFuture<HttpResponseFor<ParticipantCancelDelayedReferralResponse>> =
            cancelDelayedReferral(participantIdOrEmail, params, RequestOptions.none())

        /** @see cancelDelayedReferral */
        fun cancelDelayedReferral(
            participantIdOrEmail: String,
            params: ParticipantCancelDelayedReferralParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantCancelDelayedReferralResponse>> =
            cancelDelayedReferral(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see cancelDelayedReferral */
        fun cancelDelayedReferral(
            params: ParticipantCancelDelayedReferralParams
        ): CompletableFuture<HttpResponseFor<ParticipantCancelDelayedReferralResponse>> =
            cancelDelayedReferral(params, RequestOptions.none())

        /** @see cancelDelayedReferral */
        fun cancelDelayedReferral(
            params: ParticipantCancelDelayedReferralParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantCancelDelayedReferralResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/email`, but is otherwise the same as
         * [ParticipantServiceAsync.email].
         */
        fun email(
            participantIdOrEmail: String,
            params: ParticipantEmailParams,
        ): CompletableFuture<HttpResponseFor<ParticipantEmailResponse>> =
            email(participantIdOrEmail, params, RequestOptions.none())

        /** @see email */
        fun email(
            participantIdOrEmail: String,
            params: ParticipantEmailParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantEmailResponse>> =
            email(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see email */
        fun email(
            params: ParticipantEmailParams
        ): CompletableFuture<HttpResponseFor<ParticipantEmailResponse>> =
            email(params, RequestOptions.none())

        /** @see email */
        fun email(
            params: ParticipantEmailParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantEmailResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/activity-logs`, but is otherwise the
         * same as [ParticipantServiceAsync.listActivityLogs].
         */
        fun listActivityLogs(
            participantIdOrEmail: String,
            params: ParticipantListActivityLogsParams,
        ): CompletableFuture<HttpResponseFor<ParticipantActivityLogsResponse>> =
            listActivityLogs(participantIdOrEmail, params, RequestOptions.none())

        /** @see listActivityLogs */
        fun listActivityLogs(
            participantIdOrEmail: String,
            params: ParticipantListActivityLogsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantActivityLogsResponse>> =
            listActivityLogs(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see listActivityLogs */
        fun listActivityLogs(
            params: ParticipantListActivityLogsParams
        ): CompletableFuture<HttpResponseFor<ParticipantActivityLogsResponse>> =
            listActivityLogs(params, RequestOptions.none())

        /** @see listActivityLogs */
        fun listActivityLogs(
            params: ParticipantListActivityLogsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantActivityLogsResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/analytics`, but is otherwise the same
         * as [ParticipantServiceAsync.retrieveAnalytics].
         */
        fun retrieveAnalytics(
            participantIdOrEmail: String,
            params: ParticipantRetrieveAnalyticsParams,
        ): CompletableFuture<HttpResponseFor<ParticipantAnalyticsResponse>> =
            retrieveAnalytics(participantIdOrEmail, params, RequestOptions.none())

        /** @see retrieveAnalytics */
        fun retrieveAnalytics(
            participantIdOrEmail: String,
            params: ParticipantRetrieveAnalyticsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantAnalyticsResponse>> =
            retrieveAnalytics(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see retrieveAnalytics */
        fun retrieveAnalytics(
            params: ParticipantRetrieveAnalyticsParams
        ): CompletableFuture<HttpResponseFor<ParticipantAnalyticsResponse>> =
            retrieveAnalytics(params, RequestOptions.none())

        /** @see retrieveAnalytics */
        fun retrieveAnalytics(
            params: ParticipantRetrieveAnalyticsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantAnalyticsResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /campaign/{id}/participant/{participantIdOrEmail}/payout-destination`, but is otherwise
         * the same as [ParticipantServiceAsync.getPayoutDestination].
         */
        fun getPayoutDestination(
            participantIdOrEmail: String,
            params: ParticipantGetPayoutDestinationParams,
        ): CompletableFuture<HttpResponseFor<ParticipantGetPayoutDestinationResponse>> =
            getPayoutDestination(participantIdOrEmail, params, RequestOptions.none())

        /** @see getPayoutDestination */
        fun getPayoutDestination(
            participantIdOrEmail: String,
            params: ParticipantGetPayoutDestinationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantGetPayoutDestinationResponse>> =
            getPayoutDestination(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see getPayoutDestination */
        fun getPayoutDestination(
            params: ParticipantGetPayoutDestinationParams
        ): CompletableFuture<HttpResponseFor<ParticipantGetPayoutDestinationResponse>> =
            getPayoutDestination(params, RequestOptions.none())

        /** @see getPayoutDestination */
        fun getPayoutDestination(
            params: ParticipantGetPayoutDestinationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ParticipantGetPayoutDestinationResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /campaign/{id}/participant/{participantIdOrEmail}/payout-destination/request-confirmation`,
         * but is otherwise the same as
         * [ParticipantServiceAsync.requestPayoutDestinationConfirmation].
         */
        fun requestPayoutDestinationConfirmation(
            participantIdOrEmail: String,
            params: ParticipantRequestPayoutDestinationConfirmationParams,
        ): CompletableFuture<
            HttpResponseFor<ParticipantRequestPayoutDestinationConfirmationResponse>
        > =
            requestPayoutDestinationConfirmation(
                participantIdOrEmail,
                params,
                RequestOptions.none(),
            )

        /** @see requestPayoutDestinationConfirmation */
        fun requestPayoutDestinationConfirmation(
            participantIdOrEmail: String,
            params: ParticipantRequestPayoutDestinationConfirmationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<ParticipantRequestPayoutDestinationConfirmationResponse>
        > =
            requestPayoutDestinationConfirmation(
                params.toBuilder().participantIdOrEmail(participantIdOrEmail).build(),
                requestOptions,
            )

        /** @see requestPayoutDestinationConfirmation */
        fun requestPayoutDestinationConfirmation(
            params: ParticipantRequestPayoutDestinationConfirmationParams
        ): CompletableFuture<
            HttpResponseFor<ParticipantRequestPayoutDestinationConfirmationResponse>
        > = requestPayoutDestinationConfirmation(params, RequestOptions.none())

        /** @see requestPayoutDestinationConfirmation */
        fun requestPayoutDestinationConfirmation(
            params: ParticipantRequestPayoutDestinationConfirmationParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<ParticipantRequestPayoutDestinationConfirmationResponse>
        >
    }
}
