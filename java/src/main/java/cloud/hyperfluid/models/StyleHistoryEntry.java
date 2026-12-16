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
public final class StyleHistoryEntry {
    @JsonProperty("action")
    private String action;

    @JsonProperty("after")
    private Object after;

    @JsonProperty("before")
    private Object before;

    @JsonProperty("change_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changeId = JsonField.missing();

    @JsonProperty("changed_at")
    private OffsetDateTime changedAt;

    @JsonProperty("changed_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> changedBy = JsonField.missing();

    @JsonProperty("changed_by_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> changedByName = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("product_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> productId = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleHistoryEntry() {}

    private StyleHistoryEntry(Builder builder) {
        this.action = builder.action;
        this.after = builder.after;
        this.before = builder.before;
        this.changeId = builder.changeId;
        this.changedAt = builder.changedAt;
        this.changedBy = builder.changedBy;
        this.changedByName = builder.changedByName;
        this.id = builder.id;
        this.productId = builder.productId;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleHistoryEntry}.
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
        builder.action = action;
        builder.after = after;
        builder.before = before;
        builder.changeId = changeId;
        builder.changedAt = changedAt;
        builder.changedBy = changedBy;
        builder.changedByName = changedByName;
        builder.id = id;
        builder.productId = productId;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code after} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> after() {
        return Optional.ofNullable(after);
    }

    /**
     * The {@code before} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> before() {
        return Optional.ofNullable(before);
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changeId() {
        return changeId.asOptional();
    }

    /**
     * The {@code changed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime changedAt() {
        return Utils.required(changedAt, "changed_at");
    }

    /**
     * Absent for what the platform did (<code>editors_cleared</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> changedBy() {
        return changedBy.asOptional();
    }

    /**
     * The {@code changed_by_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> changedByName() {
        return changedByName.asOptional();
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
     * The {@code product_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> productId() {
        return productId.asOptional();
    }

    /**
     * The {@code version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> version() {
        return version.asOptional();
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
        StyleHistoryEntry that = (StyleHistoryEntry) o;
        return Objects.equals(action, that.action)
                && Objects.equals(after, that.after)
                && Objects.equals(before, that.before)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(changedAt, that.changedAt)
                && Objects.equals(changedBy, that.changedBy)
                && Objects.equals(changedByName, that.changedByName)
                && Objects.equals(id, that.id)
                && Objects.equals(productId, that.productId)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                after,
                before,
                changeId,
                changedAt,
                changedBy,
                changedByName,
                id,
                productId,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleHistoryEntry{"
                + "action="
                + action
                + ", after="
                + after
                + ", before="
                + before
                + ", changeId="
                + changeId
                + ", changedAt="
                + changedAt
                + ", changedBy="
                + changedBy
                + ", changedByName="
                + changedByName
                + ", id="
                + id
                + ", productId="
                + productId
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleHistoryEntry}. */
    public static final class Builder {
        private String action;
        private Object after;
        private Object before;
        private JsonField<UUID> changeId = JsonField.missing();
        private OffsetDateTime changedAt;
        private JsonField<UUID> changedBy = JsonField.missing();
        private JsonField<String> changedByName = JsonField.missing();
        private UUID id;
        private JsonField<UUID> productId = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code after} property.
         *
         * @param after the value
         * @return this builder
         */
        public Builder after(Object after) {
            this.after = after;
            return this;
        }

        /**
         * The {@code before} property.
         *
         * @param before the value
         * @return this builder
         */
        public Builder before(Object before) {
            this.before = before;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = JsonField.ofNullable(changeId);
            return this;
        }

        /**
         * The {@code changed_at} property.
         *
         * @param changedAt the value
         * @return this builder
         */
        public Builder changedAt(OffsetDateTime changedAt) {
            this.changedAt = changedAt;
            return this;
        }

        /**
         * Absent for what the platform did (<code>editors_cleared</code>).
         *
         * @param changedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changedBy(UUID changedBy) {
            this.changedBy = JsonField.ofNullable(changedBy);
            return this;
        }

        /**
         * The {@code changed_by_name} property.
         *
         * @param changedByName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder changedByName(String changedByName) {
            this.changedByName = JsonField.ofNullable(changedByName);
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
         * The {@code product_id} property.
         *
         * @param productId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = JsonField.ofNullable(productId);
            return this;
        }

        /**
         * The {@code version} property.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code StyleHistoryEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleHistoryEntry build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(changedAt, "changed_at");
            Utils.checkRequired(id, "id");
            return new StyleHistoryEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleHistoryEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleHistoryEntry fromJson(String json) {
        return Utils.parse(json, StyleHistoryEntry.class);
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
