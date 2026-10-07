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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Replace a workstation's attached registries.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateWorkstationSkillRegistriesRequest {
    @JsonProperty("skill_registries")
    private List<SkillRegistryRefDto> skillRegistries;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateWorkstationSkillRegistriesRequest() {}

    private UpdateWorkstationSkillRegistriesRequest(Builder builder) {
        this.skillRegistries = Utils.copyList(builder.skillRegistries);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateWorkstationSkillRegistriesRequest}.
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
        builder.skillRegistries = Utils.mutableList(skillRegistries);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The complete new list — this is a replace, not a merge, so an empty list detaches everything.
     * Capped at <code>MAX_SKILL_REGISTRIES_PER_WORKSTATION</code>.
     *
     * @return the value, never null
     */
    public List<SkillRegistryRefDto> skillRegistries() {
        return Utils.required(skillRegistries, "skill_registries");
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
        UpdateWorkstationSkillRegistriesRequest that = (UpdateWorkstationSkillRegistriesRequest) o;
        return Objects.equals(skillRegistries, that.skillRegistries)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillRegistries, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateWorkstationSkillRegistriesRequest{"
                + "skillRegistries="
                + skillRegistries
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateWorkstationSkillRegistriesRequest}. */
    public static final class Builder {
        private List<SkillRegistryRefDto> skillRegistries;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The complete new list — this is a replace, not a merge, so an empty list detaches
         * everything. Capped at <code>MAX_SKILL_REGISTRIES_PER_WORKSTATION</code>.
         *
         * @param skillRegistries the value
         * @return this builder
         */
        public Builder skillRegistries(List<SkillRegistryRefDto> skillRegistries) {
            this.skillRegistries = Utils.mutableList(skillRegistries);
            return this;
        }

        /**
         * Adds an item to {@code skill_registries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSkillRegistriesItem(SkillRegistryRefDto item) {
            if (this.skillRegistries == null) {
                this.skillRegistries = new ArrayList<>();
            }
            this.skillRegistries.add(item);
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
         * The {@code UpdateWorkstationSkillRegistriesRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateWorkstationSkillRegistriesRequest build() {
            Utils.checkRequired(skillRegistries, "skill_registries");
            return new UpdateWorkstationSkillRegistriesRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateWorkstationSkillRegistriesRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateWorkstationSkillRegistriesRequest fromJson(String json) {
        return Utils.parse(json, UpdateWorkstationSkillRegistriesRequest.class);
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
