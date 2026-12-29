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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressItemDto {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("destination")
    private String destination;

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expiresAt = JsonField.missing();

    @JsonProperty("held_by_environment")
    private Boolean heldByEnvironment;

    @JsonProperty("held_by_organization")
    private Boolean heldByOrganization;

    @JsonProperty("key")
    private String key;

    @JsonProperty("list")
    private String list;

    @JsonProperty("offered_by_platform")
    private Boolean offeredByPlatform;

    @JsonProperty("reviewed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reviewedAt = JsonField.missing();

    @JsonProperty("reviewed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reviewedBy = JsonField.missing();

    @JsonProperty("rule")
    private EgressRuleDto rule;

    @JsonProperty("status")
    private EgressItemStatusDto status;

    @JsonProperty("waiting_for")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EgressWaitingForDto> waitingFor = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressItemDto() {}

    private EgressItemDto(Builder builder) {
        this.comment = builder.comment;
        this.destination = builder.destination;
        this.expiresAt = builder.expiresAt;
        this.heldByEnvironment = builder.heldByEnvironment;
        this.heldByOrganization = builder.heldByOrganization;
        this.key = builder.key;
        this.list = builder.list;
        this.offeredByPlatform = builder.offeredByPlatform;
        this.reviewedAt = builder.reviewedAt;
        this.reviewedBy = builder.reviewedBy;
        this.rule = builder.rule;
        this.status = builder.status;
        this.waitingFor = builder.waitingFor;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressItemDto}.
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
        builder.comment = comment;
        builder.destination = destination;
        builder.expiresAt = expiresAt;
        builder.heldByEnvironment = heldByEnvironment;
        builder.heldByOrganization = heldByOrganization;
        builder.key = key;
        builder.list = list;
        builder.offeredByPlatform = offeredByPlatform;
        builder.reviewedAt = reviewedAt;
        builder.reviewedBy = reviewedBy;
        builder.rule = rule;
        builder.status = status;
        builder.waitingFor = waitingFor;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
    }

    /**
     * <code>example.com:443/TCP</code>.
     *
     * @return the value, never null
     */
    public String destination() {
        return Utils.required(destination, "destination");
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The {@code held_by_environment} property.
     *
     * @return the value, never null
     */
    public Boolean heldByEnvironment() {
        return Utils.required(heldByEnvironment, "held_by_environment");
    }

    /**
     * The organization's list holds it (the environment's list must too).
     *
     * @return the value, never null
     */
    public Boolean heldByOrganization() {
        return Utils.required(heldByOrganization, "held_by_organization");
    }

    /**
     * Stable identity of the item inside its list (destination and port entry).
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code list} property.
     *
     * @return the value, never null
     */
    public String list() {
        return Utils.required(list, "list");
    }

    /**
     * The platform offers it: a reviewer of the organization may accept it alone.
     *
     * @return the value, never null
     */
    public Boolean offeredByPlatform() {
        return Utils.required(offeredByPlatform, "offered_by_platform");
    }

    /**
     * The {@code reviewed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reviewedAt() {
        return reviewedAt.asOptional();
    }

    /**
     * The {@code reviewed_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reviewedBy() {
        return reviewedBy.asOptional();
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public EgressRuleDto rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public EgressItemStatusDto status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code waiting_for} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EgressWaitingForDto> waitingFor() {
        return waitingFor.asOptional();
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
        EgressItemDto that = (EgressItemDto) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(destination, that.destination)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(heldByEnvironment, that.heldByEnvironment)
                && Objects.equals(heldByOrganization, that.heldByOrganization)
                && Objects.equals(key, that.key)
                && Objects.equals(list, that.list)
                && Objects.equals(offeredByPlatform, that.offeredByPlatform)
                && Objects.equals(reviewedAt, that.reviewedAt)
                && Objects.equals(reviewedBy, that.reviewedBy)
                && Objects.equals(rule, that.rule)
                && Objects.equals(status, that.status)
                && Objects.equals(waitingFor, that.waitingFor)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment,
                destination,
                expiresAt,
                heldByEnvironment,
                heldByOrganization,
                key,
                list,
                offeredByPlatform,
                reviewedAt,
                reviewedBy,
                rule,
                status,
                waitingFor,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressItemDto{"
                + "comment="
                + comment
                + ", destination="
                + destination
                + ", expiresAt="
                + expiresAt
                + ", heldByEnvironment="
                + heldByEnvironment
                + ", heldByOrganization="
                + heldByOrganization
                + ", key="
                + key
                + ", list="
                + list
                + ", offeredByPlatform="
                + offeredByPlatform
                + ", reviewedAt="
                + reviewedAt
                + ", reviewedBy="
                + reviewedBy
                + ", rule="
                + rule
                + ", status="
                + status
                + ", waitingFor="
                + waitingFor
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressItemDto}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private String destination;
        private JsonField<String> expiresAt = JsonField.missing();
        private Boolean heldByEnvironment;
        private Boolean heldByOrganization;
        private String key;
        private String list;
        private Boolean offeredByPlatform;
        private JsonField<String> reviewedAt = JsonField.missing();
        private JsonField<String> reviewedBy = JsonField.missing();
        private EgressRuleDto rule;
        private EgressItemStatusDto status;
        private JsonField<EgressWaitingForDto> waitingFor = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
            return this;
        }

        /**
         * <code>example.com:443/TCP</code>.
         *
         * @param destination the value
         * @return this builder
         */
        public Builder destination(String destination) {
            this.destination = destination;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(String expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The {@code held_by_environment} property.
         *
         * @param heldByEnvironment the value
         * @return this builder
         */
        public Builder heldByEnvironment(Boolean heldByEnvironment) {
            this.heldByEnvironment = heldByEnvironment;
            return this;
        }

        /**
         * The organization's list holds it (the environment's list must too).
         *
         * @param heldByOrganization the value
         * @return this builder
         */
        public Builder heldByOrganization(Boolean heldByOrganization) {
            this.heldByOrganization = heldByOrganization;
            return this;
        }

        /**
         * Stable identity of the item inside its list (destination and port entry).
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code list} property.
         *
         * @param list the value
         * @return this builder
         */
        public Builder list(String list) {
            this.list = list;
            return this;
        }

        /**
         * The platform offers it: a reviewer of the organization may accept it alone.
         *
         * @param offeredByPlatform the value
         * @return this builder
         */
        public Builder offeredByPlatform(Boolean offeredByPlatform) {
            this.offeredByPlatform = offeredByPlatform;
            return this;
        }

        /**
         * The {@code reviewed_at} property.
         *
         * @param reviewedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewedAt(String reviewedAt) {
            this.reviewedAt = JsonField.ofNullable(reviewedAt);
            return this;
        }

        /**
         * The {@code reviewed_by} property.
         *
         * @param reviewedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reviewedBy(String reviewedBy) {
            this.reviewedBy = JsonField.ofNullable(reviewedBy);
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(EgressRuleDto rule) {
            this.rule = rule;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(EgressItemStatusDto status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code waiting_for} property.
         *
         * @param waitingFor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waitingFor(EgressWaitingForDto waitingFor) {
            this.waitingFor = JsonField.ofNullable(waitingFor);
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
         * The {@code EgressItemDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressItemDto build() {
            Utils.checkRequired(destination, "destination");
            Utils.checkRequired(heldByEnvironment, "held_by_environment");
            Utils.checkRequired(heldByOrganization, "held_by_organization");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(list, "list");
            Utils.checkRequired(offeredByPlatform, "offered_by_platform");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(status, "status");
            return new EgressItemDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressItemDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressItemDto fromJson(String json) {
        return Utils.parse(json, EgressItemDto.class);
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
