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
import java.util.UUID;

/**
 * An egress list of an environment was created, edited or deleted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressListChangedLog {
    @JsonProperty("action")
    private EgressListAction action;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("items")
    private Integer items;

    @JsonProperty("list")
    private String list;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressListChangedLog() {}

    private EgressListChangedLog(Builder builder) {
        this.action = builder.action;
        this.harborId = builder.harborId;
        this.items = builder.items;
        this.list = builder.list;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressListChangedLog}.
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
        builder.harborId = harborId;
        builder.items = items;
        builder.list = list;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public EgressListAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * Items of the list after the change (0 for a deletion).
     *
     * @return the value, never null
     */
    public Integer items() {
        return Utils.required(items, "items");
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
        EgressListChangedLog that = (EgressListChangedLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(items, that.items)
                && Objects.equals(list, that.list)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, harborId, items, list, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressListChangedLog{"
                + "action="
                + action
                + ", harborId="
                + harborId
                + ", items="
                + items
                + ", list="
                + list
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressListChangedLog}. */
    public static final class Builder {
        private EgressListAction action;
        private UUID harborId;
        private Integer items;
        private String list;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(EgressListAction action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * Items of the list after the change (0 for a deletion).
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(Integer items) {
            this.items = items;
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
         * The {@code EgressListChangedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressListChangedLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(list, "list");
            return new EgressListChangedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressListChangedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressListChangedLog fromJson(String json) {
        return Utils.parse(json, EgressListChangedLog.class);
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
