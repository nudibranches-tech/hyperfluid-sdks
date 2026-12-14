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

/**
 * One change of one rule: who, when, from what to what.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuleHistoryEntry {
    @JsonProperty("action")
    private RuleAction action;

    @JsonProperty("after")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RuleSnapshot> after = JsonField.missing();

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RuleSnapshot> before = JsonField.missing();

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("rule_id")
    private UUID ruleId;

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuleHistoryEntry() {}

    private RuleHistoryEntry(Builder builder) {
        this.action = builder.action;
        this.after = builder.after;
        this.at = builder.at;
        this.before = builder.before;
        this.by = builder.by;
        this.id = builder.id;
        this.ruleId = builder.ruleId;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuleHistoryEntry}.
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
        builder.at = at;
        builder.before = before;
        builder.by = by;
        builder.id = id;
        builder.ruleId = ruleId;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public RuleAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code after} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RuleSnapshot> after() {
        return after.asOptional();
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RuleSnapshot> before() {
        return before.asOptional();
    }

    /**
     * Absent on a seeded rule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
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
     * The {@code rule_id} property.
     *
     * @return the value, never null
     */
    public UUID ruleId() {
        return Utils.required(ruleId, "rule_id");
    }

    /**
     * The rule's version after the change; its last version on a delete.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        RuleHistoryEntry that = (RuleHistoryEntry) o;
        return Objects.equals(action, that.action)
                && Objects.equals(after, that.after)
                && Objects.equals(at, that.at)
                && Objects.equals(before, that.before)
                && Objects.equals(by, that.by)
                && Objects.equals(id, that.id)
                && Objects.equals(ruleId, that.ruleId)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action, after, at, before, by, id, ruleId, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "RuleHistoryEntry{"
                + "action="
                + action
                + ", after="
                + after
                + ", at="
                + at
                + ", before="
                + before
                + ", by="
                + by
                + ", id="
                + id
                + ", ruleId="
                + ruleId
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuleHistoryEntry}. */
    public static final class Builder {
        private RuleAction action;
        private JsonField<RuleSnapshot> after = JsonField.missing();
        private OffsetDateTime at;
        private JsonField<RuleSnapshot> before = JsonField.missing();
        private JsonField<UUID> by = JsonField.missing();
        private UUID id;
        private UUID ruleId;
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(RuleAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code after} property.
         *
         * @param after the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder after(RuleSnapshot after) {
            this.after = JsonField.ofNullable(after);
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code before} property.
         *
         * @param before the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder before(RuleSnapshot before) {
            this.before = JsonField.ofNullable(before);
            return this;
        }

        /**
         * Absent on a seeded rule.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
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
         * The {@code rule_id} property.
         *
         * @param ruleId the value
         * @return this builder
         */
        public Builder ruleId(UUID ruleId) {
            this.ruleId = ruleId;
            return this;
        }

        /**
         * The rule's version after the change; its last version on a delete.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code RuleHistoryEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuleHistoryEntry build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(ruleId, "rule_id");
            Utils.checkRequired(version, "version");
            return new RuleHistoryEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuleHistoryEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuleHistoryEntry fromJson(String json) {
        return Utils.parse(json, RuleHistoryEntry.class);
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
