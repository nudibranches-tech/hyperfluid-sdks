// This file is @generated
package cloud.hyperfluid.models;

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
import java.util.UUID;

/**
 * Audit payload for a change of one of the organization's tool servers. Never a credential: only
 * that one was set, and for which address.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpServerChangedLog {
    @JsonProperty("action")
    private McpServerAction action;

    @JsonProperty("attempt_id")
    private UUID attemptId;

    @JsonProperty("catalog_entry")
    private String catalogEntry;

    @JsonProperty("details")
    private Map<String, String> details;

    @JsonProperty("outcome")
    private McpServerChangeOutcome outcome;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpServerChangedLog() {}

    private McpServerChangedLog(Builder builder) {
        this.action = builder.action;
        this.attemptId = builder.attemptId;
        this.catalogEntry = builder.catalogEntry;
        this.details = Utils.copyMap(builder.details);
        this.outcome = builder.outcome;
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpServerChangedLog}.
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
        builder.attemptId = attemptId;
        builder.catalogEntry = catalogEntry;
        builder.details = Utils.mutableMap(details);
        builder.outcome = outcome;
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public McpServerAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code attempt_id} property.
     *
     * @return the value, never null
     */
    public UUID attemptId() {
        return Utils.required(attemptId, "attempt_id");
    }

    /**
     * The catalog entry the server uses.
     *
     * @return the value, never null
     */
    public String catalogEntry() {
        return Utils.required(catalogEntry, "catalog_entry");
    }

    /**
     * What changed, field by field.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> details() {
        return Optional.ofNullable(details);
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public McpServerChangeOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The server's name, named <code>resource_id</code> so the audit-log API's <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        McpServerChangedLog that = (McpServerChangedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(attemptId, that.attemptId)
                && Objects.equals(catalogEntry, that.catalogEntry)
                && Objects.equals(details, that.details)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                attemptId,
                catalogEntry,
                details,
                outcome,
                resourceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpServerChangedLog{"
                + "action="
                + action
                + ", attemptId="
                + attemptId
                + ", catalogEntry="
                + catalogEntry
                + ", details="
                + details
                + ", outcome="
                + outcome
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpServerChangedLog}. */
    public static final class Builder {
        private McpServerAction action;
        private UUID attemptId;
        private String catalogEntry;
        private Map<String, String> details;
        private McpServerChangeOutcome outcome;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(McpServerAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code attempt_id} property.
         *
         * @param attemptId the value
         * @return this builder
         */
        public Builder attemptId(UUID attemptId) {
            this.attemptId = attemptId;
            return this;
        }

        /**
         * The catalog entry the server uses.
         *
         * @param catalogEntry the value
         * @return this builder
         */
        public Builder catalogEntry(String catalogEntry) {
            this.catalogEntry = catalogEntry;
            return this;
        }

        /**
         * What changed, field by field.
         *
         * @param details the value
         * @return this builder
         */
        public Builder details(Map<String, String> details) {
            this.details = Utils.mutableMap(details);
            return this;
        }

        /**
         * Puts an entry in {@code details}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDetailsItem(String key, String item) {
            if (this.details == null) {
                this.details = new LinkedHashMap<>();
            }
            this.details.put(key, item);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(McpServerChangeOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The server's name, named <code>resource_id</code> so the audit-log API's <code>
         * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code McpServerChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpServerChangedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(attemptId, "attempt_id");
            Utils.checkRequired(catalogEntry, "catalog_entry");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(resourceId, "resource_id");
            return new McpServerChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpServerChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpServerChangedLog fromJson(String json) {
        return Utils.parse(json, McpServerChangedLog.class);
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
