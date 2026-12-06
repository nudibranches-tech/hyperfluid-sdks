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
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class ApprovalView {
    @JsonProperty("approver")
    private PersonView approver;

    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AccessRequestImpact> context = JsonField.missing();

    @JsonProperty("context_recorded")
    private Boolean contextRecorded;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private ApprovalKind kind;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ApprovalView() {}

    private ApprovalView(Builder builder) {
        this.approver = builder.approver;
        this.comment = builder.comment;
        this.context = builder.context;
        this.contextRecorded = builder.contextRecorded;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.kind = builder.kind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ApprovalView}.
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
        builder.approver = approver;
        builder.comment = comment;
        builder.context = context;
        builder.contextRecorded = contextRecorded;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.kind = kind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approver} property.
     *
     * @return the value, never null
     */
    public PersonView approver() {
        return Utils.required(approver, "approver");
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
     * The {@code context} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AccessRequestImpact> context() {
        return context.asOptional();
    }

    /**
     * A frozen context was recorded with this approval.
     *
     * @return the value, never null
     */
    public Boolean contextRecorded() {
        return Utils.required(contextRecorded, "context_recorded");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ApprovalKind kind() {
        return Utils.required(kind, "kind");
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
        ApprovalView that = (ApprovalView) o;
        return Objects.equals(approver, that.approver)
                && Objects.equals(comment, that.comment)
                && Objects.equals(context, that.context)
                && Objects.equals(contextRecorded, that.contextRecorded)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approver,
                comment,
                context,
                contextRecorded,
                createdAt,
                id,
                kind,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ApprovalView{"
                + "approver="
                + approver
                + ", comment="
                + comment
                + ", context="
                + context
                + ", contextRecorded="
                + contextRecorded
                + ", createdAt="
                + createdAt
                + ", id="
                + id
                + ", kind="
                + kind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ApprovalView}. */
    public static final class Builder {
        private PersonView approver;
        private JsonField<String> comment = JsonField.missing();
        private JsonField<AccessRequestImpact> context = JsonField.missing();
        private Boolean contextRecorded;
        private OffsetDateTime createdAt;
        private UUID id;
        private ApprovalKind kind;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approver} property.
         *
         * @param approver the value
         * @return this builder
         */
        public Builder approver(PersonView approver) {
            this.approver = approver;
            return this;
        }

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
         * The {@code context} property.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(AccessRequestImpact context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * A frozen context was recorded with this approval.
         *
         * @param contextRecorded the value
         * @return this builder
         */
        public Builder contextRecorded(Boolean contextRecorded) {
            this.contextRecorded = contextRecorded;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ApprovalKind kind) {
            this.kind = kind;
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
         * The {@code ApprovalView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ApprovalView build() {
            Utils.checkRequired(approver, "approver");
            Utils.checkRequired(contextRecorded, "context_recorded");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            return new ApprovalView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ApprovalView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ApprovalView fromJson(String json) {
        return Utils.parse(json, ApprovalView.class);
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
