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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DomainVerificationResponse {
    @JsonProperty("apex")
    private String apex;

    @JsonProperty("appsUsing")
    private List<AppUsageRef> appsUsing;

    @JsonProperty("createdAt")
    private OffsetDateTime createdAt;

    @JsonProperty("expectedTxtRecord")
    private String expectedTxtRecord;

    @JsonProperty("expectedTxtValue")
    private String expectedTxtValue;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("lastCheckError")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastCheckError = JsonField.missing();

    @JsonProperty("lastCheckedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastCheckedAt = JsonField.missing();

    @JsonProperty("organizationId")
    private UUID organizationId;

    @JsonProperty("state")
    private DomainVerificationStateDto state;

    @JsonProperty("verifiedAt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> verifiedAt = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DomainVerificationResponse() {}

    private DomainVerificationResponse(Builder builder) {
        this.apex = builder.apex;
        this.appsUsing = Utils.copyList(builder.appsUsing);
        this.createdAt = builder.createdAt;
        this.expectedTxtRecord = builder.expectedTxtRecord;
        this.expectedTxtValue = builder.expectedTxtValue;
        this.id = builder.id;
        this.lastCheckError = builder.lastCheckError;
        this.lastCheckedAt = builder.lastCheckedAt;
        this.organizationId = builder.organizationId;
        this.state = builder.state;
        this.verifiedAt = builder.verifiedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DomainVerificationResponse}.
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
        builder.apex = apex;
        builder.appsUsing = Utils.mutableList(appsUsing);
        builder.createdAt = createdAt;
        builder.expectedTxtRecord = expectedTxtRecord;
        builder.expectedTxtValue = expectedTxtValue;
        builder.id = id;
        builder.lastCheckError = lastCheckError;
        builder.lastCheckedAt = lastCheckedAt;
        builder.organizationId = organizationId;
        builder.state = state;
        builder.verifiedAt = verifiedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Apex domain being verified, e.g. <code>acme.com</code>.
     *
     * @return the value, never null
     */
    public String apex() {
        return Utils.required(apex, "apex");
    }

    /**
     * ContainerApps in the same org that have a <code>customDomain</code> falling under this apex.
     * Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AppUsageRef>> appsUsing() {
        return Optional.ofNullable(appsUsing);
    }

    /**
     * The {@code createdAt} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "createdAt");
    }

    /**
     * Pre-computed DNS record name where the user must place the TXT challenge, e.g. <code>
     * _hyperfluid-challenge.acme.com</code>.
     *
     * @return the value, never null
     */
    public String expectedTxtRecord() {
        return Utils.required(expectedTxtRecord, "expectedTxtRecord");
    }

    /**
     * Pre-computed TXT value the user must publish, e.g. <code>
     * hyperfluid-domain-verification=ABCD1234...</code>.
     *
     * @return the value, never null
     */
    public String expectedTxtValue() {
        return Utils.required(expectedTxtValue, "expectedTxtValue");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Error from the most recent failed poll. Cleared on success.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastCheckError() {
        return lastCheckError.asOptional();
    }

    /**
     * Timestamp of the most recent poll attempt (regardless of outcome).
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastCheckedAt() {
        return lastCheckedAt.asOptional();
    }

    /**
     * The {@code organizationId} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organizationId");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public DomainVerificationStateDto state() {
        return Utils.required(state, "state");
    }

    /**
     * Timestamp at which ownership was successfully verified.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> verifiedAt() {
        return verifiedAt.asOptional();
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
        DomainVerificationResponse that = (DomainVerificationResponse) o;
        return Objects.equals(apex, that.apex)
                && Objects.equals(appsUsing, that.appsUsing)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(expectedTxtRecord, that.expectedTxtRecord)
                && Objects.equals(expectedTxtValue, that.expectedTxtValue)
                && Objects.equals(id, that.id)
                && Objects.equals(lastCheckError, that.lastCheckError)
                && Objects.equals(lastCheckedAt, that.lastCheckedAt)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(state, that.state)
                && Objects.equals(verifiedAt, that.verifiedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apex,
                appsUsing,
                createdAt,
                expectedTxtRecord,
                expectedTxtValue,
                id,
                lastCheckError,
                lastCheckedAt,
                organizationId,
                state,
                verifiedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DomainVerificationResponse{"
                + "apex="
                + apex
                + ", appsUsing="
                + appsUsing
                + ", createdAt="
                + createdAt
                + ", expectedTxtRecord="
                + expectedTxtRecord
                + ", expectedTxtValue="
                + expectedTxtValue
                + ", id="
                + id
                + ", lastCheckError="
                + lastCheckError
                + ", lastCheckedAt="
                + lastCheckedAt
                + ", organizationId="
                + organizationId
                + ", state="
                + state
                + ", verifiedAt="
                + verifiedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DomainVerificationResponse}. */
    public static final class Builder {
        private String apex;
        private List<AppUsageRef> appsUsing;
        private OffsetDateTime createdAt;
        private String expectedTxtRecord;
        private String expectedTxtValue;
        private UUID id;
        private JsonField<String> lastCheckError = JsonField.missing();
        private JsonField<OffsetDateTime> lastCheckedAt = JsonField.missing();
        private UUID organizationId;
        private DomainVerificationStateDto state;
        private JsonField<OffsetDateTime> verifiedAt = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Apex domain being verified, e.g. <code>acme.com</code>.
         *
         * @param apex the value
         * @return this builder
         */
        public Builder apex(String apex) {
            this.apex = apex;
            return this;
        }

        /**
         * ContainerApps in the same org that have a <code>customDomain</code> falling under this
         * apex. Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
         *
         * @param appsUsing the value
         * @return this builder
         */
        public Builder appsUsing(List<AppUsageRef> appsUsing) {
            this.appsUsing = Utils.mutableList(appsUsing);
            return this;
        }

        /**
         * Adds an item to {@code appsUsing}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppsUsingItem(AppUsageRef item) {
            if (this.appsUsing == null) {
                this.appsUsing = new ArrayList<>();
            }
            this.appsUsing.add(item);
            return this;
        }

        /**
         * The {@code createdAt} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Pre-computed DNS record name where the user must place the TXT challenge, e.g. <code>
         * _hyperfluid-challenge.acme.com</code>.
         *
         * @param expectedTxtRecord the value
         * @return this builder
         */
        public Builder expectedTxtRecord(String expectedTxtRecord) {
            this.expectedTxtRecord = expectedTxtRecord;
            return this;
        }

        /**
         * Pre-computed TXT value the user must publish, e.g. <code>
         * hyperfluid-domain-verification=ABCD1234...</code>.
         *
         * @param expectedTxtValue the value
         * @return this builder
         */
        public Builder expectedTxtValue(String expectedTxtValue) {
            this.expectedTxtValue = expectedTxtValue;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Error from the most recent failed poll. Cleared on success.
         *
         * @param lastCheckError the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCheckError(String lastCheckError) {
            this.lastCheckError = JsonField.ofNullable(lastCheckError);
            return this;
        }

        /**
         * Timestamp of the most recent poll attempt (regardless of outcome).
         *
         * @param lastCheckedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCheckedAt(OffsetDateTime lastCheckedAt) {
            this.lastCheckedAt = JsonField.ofNullable(lastCheckedAt);
            return this;
        }

        /**
         * The {@code organizationId} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(DomainVerificationStateDto state) {
            this.state = state;
            return this;
        }

        /**
         * Timestamp at which ownership was successfully verified.
         *
         * @param verifiedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder verifiedAt(OffsetDateTime verifiedAt) {
            this.verifiedAt = JsonField.ofNullable(verifiedAt);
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
         * The {@code DomainVerificationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DomainVerificationResponse build() {
            Utils.checkRequired(apex, "apex");
            Utils.checkRequired(createdAt, "createdAt");
            Utils.checkRequired(expectedTxtRecord, "expectedTxtRecord");
            Utils.checkRequired(expectedTxtValue, "expectedTxtValue");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organizationId");
            Utils.checkRequired(state, "state");
            return new DomainVerificationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DomainVerificationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DomainVerificationResponse fromJson(String json) {
        return Utils.parse(json, DomainVerificationResponse.class);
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
