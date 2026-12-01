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

/**
 * One end of a placement: a group, named for the tenant.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WorkloadPlacementGroupRef {
    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("group")
    private String group;

    @JsonProperty("shared_pool")
    private Boolean sharedPool;

    @JsonProperty("source")
    private PlacementSource source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WorkloadPlacementGroupRef() {}

    private WorkloadPlacementGroupRef(Builder builder) {
        this.displayName = builder.displayName;
        this.group = builder.group;
        this.sharedPool = builder.sharedPool;
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WorkloadPlacementGroupRef}.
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
        builder.displayName = displayName;
        builder.group = group;
        builder.sharedPool = sharedPool;
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The group's name, as the platform administrator wrote it. <code>None</code> for the shared
     * pool (the console names it from its translations) and for a group that no longer exists.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * The group id; <code>shared-pool</code> for the shared pool.
     *
     * @return the value, never null
     */
    public String group() {
        return Utils.required(group, "group");
    }

    /**
     * Whether this is the built-in shared pool (D7).
     *
     * @return the value, never null
     */
    public Boolean sharedPool() {
        return Utils.required(sharedPool, "shared_pool");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public PlacementSource source() {
        return Utils.required(source, "source");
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
        WorkloadPlacementGroupRef that = (WorkloadPlacementGroupRef) o;
        return Objects.equals(displayName, that.displayName)
                && Objects.equals(group, that.group)
                && Objects.equals(sharedPool, that.sharedPool)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(displayName, group, sharedPool, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "WorkloadPlacementGroupRef{"
                + "displayName="
                + displayName
                + ", group="
                + group
                + ", sharedPool="
                + sharedPool
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WorkloadPlacementGroupRef}. */
    public static final class Builder {
        private JsonField<String> displayName = JsonField.missing();
        private String group;
        private Boolean sharedPool;
        private PlacementSource source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The group's name, as the platform administrator wrote it. <code>None</code> for the
         * shared pool (the console names it from its translations) and for a group that no longer
         * exists.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * The group id; <code>shared-pool</code> for the shared pool.
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
            return this;
        }

        /**
         * Whether this is the built-in shared pool (D7).
         *
         * @param sharedPool the value
         * @return this builder
         */
        public Builder sharedPool(Boolean sharedPool) {
            this.sharedPool = sharedPool;
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(PlacementSource source) {
            this.source = source;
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
         * The {@code WorkloadPlacementGroupRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WorkloadPlacementGroupRef build() {
            Utils.checkRequired(group, "group");
            Utils.checkRequired(sharedPool, "shared_pool");
            Utils.checkRequired(source, "source");
            return new WorkloadPlacementGroupRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code WorkloadPlacementGroupRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static WorkloadPlacementGroupRef fromJson(String json) {
        return Utils.parse(json, WorkloadPlacementGroupRef.class);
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
