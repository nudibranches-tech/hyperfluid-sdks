// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the gateway reports about one call with a peer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PeerCallReport {
    @JsonProperty("data_tags")
    private List<String> dataTags;

    @JsonProperty("direction")
    private PeerCallDirection direction;

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("jti")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> jti = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("organization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organization = JsonField.missing();

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CallOutcome> outcome = JsonField.missing();

    @JsonProperty("peer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> peer = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("request_bytes")
    private Long requestBytes;

    @JsonProperty("request_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requestId = JsonField.missing();

    @JsonProperty("required_certifications")
    private List<String> requiredCertifications;

    @JsonProperty("response_bytes")
    private Long responseBytes;

    @JsonProperty("site")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> site = JsonField.missing();

    @JsonProperty("subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subject = JsonField.missing();

    @JsonProperty("usage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PeerCallUsage> usage = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PeerCallReport() {}

    private PeerCallReport(Builder builder) {
        this.dataTags = Utils.copyList(builder.dataTags);
        this.direction = builder.direction;
        this.durationMs = builder.durationMs;
        this.jti = builder.jti;
        this.model = builder.model;
        this.organization = builder.organization;
        this.outcome = builder.outcome;
        this.peer = builder.peer;
        this.reason = builder.reason;
        this.requestBytes = builder.requestBytes;
        this.requestId = builder.requestId;
        this.requiredCertifications = Utils.copyList(builder.requiredCertifications);
        this.responseBytes = builder.responseBytes;
        this.site = builder.site;
        this.subject = builder.subject;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PeerCallReport}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.dataTags = Utils.mutableList(dataTags);
        builder.direction = direction;
        builder.durationMs = durationMs;
        builder.jti = jti;
        builder.model = model;
        builder.organization = organization;
        builder.outcome = outcome;
        builder.peer = peer;
        builder.reason = reason;
        builder.requestBytes = requestBytes;
        builder.requestId = requestId;
        builder.requiredCertifications = Utils.mutableList(requiredCertifications);
        builder.responseBytes = responseBytes;
        builder.site = site;
        builder.subject = subject;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code data_tags} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> dataTags() {
        return Optional.ofNullable(dataTags);
    }

    /**
     * The {@code direction} property.
     *
     * @return the value, never null
     */
    public PeerCallDirection direction() {
        return Utils.required(direction, "direction");
    }

    /**
     * The {@code duration_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * Id of the signed assertion, the same on both sides.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> jti() {
        return jti.asOptional();
    }

    /**
     * The model as the assertion names it. Absent on the refusal of one we do not lend.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The organization of *this* installation the call belongs to: the one that sent it, or the one
     * that receives the calls of the peer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organization() {
        return organization.asOptional();
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CallOutcome> outcome() {
        return outcome.asOptional();
    }

    /**
     * Federation id of the peer. Absent on a call whose signature was not verified: nothing vouches
     * for what it claims.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> peer() {
        return peer.asOptional();
    }

    /**
     * A code of ours when the call did not succeed. Never text of the peer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Bytes of the signed body.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> requestBytes() {
        return Optional.ofNullable(requestBytes);
    }

    /**
     * Our own request id. Outbound only: the peer never sends its own.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requestId() {
        return requestId.asOptional();
    }

    /**
     * The {@code required_certifications} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> requiredCertifications() {
        return Optional.ofNullable(requiredCertifications);
    }

    /**
     * Bytes of the answer that were relayed.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> responseBytes() {
        return Optional.ofNullable(responseBytes);
    }

    /**
     * Our own record of the peer (<code>InferenceSite</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> site() {
        return site.asOptional();
    }

    /**
     * Pseudonym of the tenant the peer calls for. Inbound only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subject() {
        return subject.asOptional();
    }

    /**
     * The {@code usage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PeerCallUsage> usage() {
        return usage.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PeerCallReport that = (PeerCallReport) o;
        return Objects.equals(dataTags, that.dataTags)
                && Objects.equals(direction, that.direction)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(jti, that.jti)
                && Objects.equals(model, that.model)
                && Objects.equals(organization, that.organization)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(peer, that.peer)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requestBytes, that.requestBytes)
                && Objects.equals(requestId, that.requestId)
                && Objects.equals(requiredCertifications, that.requiredCertifications)
                && Objects.equals(responseBytes, that.responseBytes)
                && Objects.equals(site, that.site)
                && Objects.equals(subject, that.subject)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dataTags,
                direction,
                durationMs,
                jti,
                model,
                organization,
                outcome,
                peer,
                reason,
                requestBytes,
                requestId,
                requiredCertifications,
                responseBytes,
                site,
                subject,
                usage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PeerCallReport{"
                + "dataTags="
                + dataTags
                + ", direction="
                + direction
                + ", durationMs="
                + durationMs
                + ", jti="
                + jti
                + ", model="
                + model
                + ", organization="
                + organization
                + ", outcome="
                + outcome
                + ", peer="
                + peer
                + ", reason="
                + reason
                + ", requestBytes="
                + requestBytes
                + ", requestId="
                + requestId
                + ", requiredCertifications="
                + requiredCertifications
                + ", responseBytes="
                + responseBytes
                + ", site="
                + site
                + ", subject="
                + subject
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PeerCallReport}. */
    public static final class Builder {
        private List<String> dataTags;
        private PeerCallDirection direction;
        private JsonField<Long> durationMs = JsonField.missing();
        private JsonField<String> jti = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> organization = JsonField.missing();
        private JsonField<CallOutcome> outcome = JsonField.missing();
        private JsonField<String> peer = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private Long requestBytes;
        private JsonField<String> requestId = JsonField.missing();
        private List<String> requiredCertifications;
        private Long responseBytes;
        private JsonField<String> site = JsonField.missing();
        private JsonField<String> subject = JsonField.missing();
        private JsonField<PeerCallUsage> usage = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code data_tags} property.
         *
         * @param dataTags the value
         * @return this builder
         */
        public Builder dataTags(List<String> dataTags) {
            this.dataTags = Utils.mutableList(dataTags);
            return this;
        }

        /**
         * Adds an item to {@code data_tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataTagsItem(String item) {
            if (this.dataTags == null) {
                this.dataTags = new ArrayList<>();
            }
            this.dataTags.add(item);
            return this;
        }

        /**
         * The {@code direction} property.
         *
         * @param direction the value
         * @return this builder
         */
        public Builder direction(PeerCallDirection direction) {
            this.direction = direction;
            return this;
        }

        /**
         * The {@code duration_ms} property.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * Id of the signed assertion, the same on both sides.
         *
         * @param jti the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jti(String jti) {
            this.jti = JsonField.ofNullable(jti);
            return this;
        }

        /**
         * The model as the assertion names it. Absent on the refusal of one we do not lend.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The organization of *this* installation the call belongs to: the one that sent it, or the
         * one that receives the calls of the peer.
         *
         * @param organization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organization(String organization) {
            this.organization = JsonField.ofNullable(organization);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outcome(CallOutcome outcome) {
            this.outcome = JsonField.ofNullable(outcome);
            return this;
        }

        /**
         * Federation id of the peer. Absent on a call whose signature was not verified: nothing
         * vouches for what it claims.
         *
         * @param peer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder peer(String peer) {
            this.peer = JsonField.ofNullable(peer);
            return this;
        }

        /**
         * A code of ours when the call did not succeed. Never text of the peer.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Bytes of the signed body.
         *
         * @param requestBytes the value
         * @return this builder
         */
        public Builder requestBytes(Long requestBytes) {
            this.requestBytes = requestBytes;
            return this;
        }

        /**
         * Our own request id. Outbound only: the peer never sends its own.
         *
         * @param requestId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requestId(String requestId) {
            this.requestId = JsonField.ofNullable(requestId);
            return this;
        }

        /**
         * The {@code required_certifications} property.
         *
         * @param requiredCertifications the value
         * @return this builder
         */
        public Builder requiredCertifications(List<String> requiredCertifications) {
            this.requiredCertifications = Utils.mutableList(requiredCertifications);
            return this;
        }

        /**
         * Adds an item to {@code required_certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequiredCertificationsItem(String item) {
            if (this.requiredCertifications == null) {
                this.requiredCertifications = new ArrayList<>();
            }
            this.requiredCertifications.add(item);
            return this;
        }

        /**
         * Bytes of the answer that were relayed.
         *
         * @param responseBytes the value
         * @return this builder
         */
        public Builder responseBytes(Long responseBytes) {
            this.responseBytes = responseBytes;
            return this;
        }

        /**
         * Our own record of the peer (<code>InferenceSite</code>).
         *
         * @param site the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder site(String site) {
            this.site = JsonField.ofNullable(site);
            return this;
        }

        /**
         * Pseudonym of the tenant the peer calls for. Inbound only.
         *
         * @param subject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = JsonField.ofNullable(subject);
            return this;
        }

        /**
         * The {@code usage} property.
         *
         * @param usage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder usage(PeerCallUsage usage) {
            this.usage = JsonField.ofNullable(usage);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code PeerCallReport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PeerCallReport build() {
            Utils.checkRequired(direction, "direction");
            return new PeerCallReport(this);
        }
    }

    /**
     * Parse {@code json} as {@code PeerCallReport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PeerCallReport fromJson(String json) {
        return Utils.parse(json, PeerCallReport.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
