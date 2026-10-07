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
 * Wire shape of <code>DevWorkstation.spec.network</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DevWorkstationNetworkResponse {
    @JsonProperty("allowlists")
    private List<String> allowlists;

    @JsonProperty("egress_profile")
    private String egressProfile;

    @JsonProperty("extra_fqdns")
    private List<String> extraFqdns;

    @JsonProperty("llm_providers")
    private List<String> llmProviders;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DevWorkstationNetworkResponse() {}

    private DevWorkstationNetworkResponse(Builder builder) {
        this.allowlists = Utils.copyList(builder.allowlists);
        this.egressProfile = builder.egressProfile;
        this.extraFqdns = Utils.copyList(builder.extraFqdns);
        this.llmProviders = Utils.copyList(builder.llmProviders);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DevWorkstationNetworkResponse}.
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
        builder.allowlists = Utils.mutableList(allowlists);
        builder.egressProfile = egressProfile;
        builder.extraFqdns = Utils.mutableList(extraFqdns);
        builder.llmProviders = Utils.mutableList(llmProviders);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code allowlists} property.
     *
     * @return the value, never null
     */
    public List<String> allowlists() {
        return Utils.required(allowlists, "allowlists");
    }

    /**
     * The {@code egress_profile} property.
     *
     * @return the value, never null
     */
    public String egressProfile() {
        return Utils.required(egressProfile, "egress_profile");
    }

    /**
     * The {@code extra_fqdns} property.
     *
     * @return the value, never null
     */
    public List<String> extraFqdns() {
        return Utils.required(extraFqdns, "extra_fqdns");
    }

    /**
     * The {@code llm_providers} property.
     *
     * @return the value, never null
     */
    public List<String> llmProviders() {
        return Utils.required(llmProviders, "llm_providers");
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
        DevWorkstationNetworkResponse that = (DevWorkstationNetworkResponse) o;
        return Objects.equals(allowlists, that.allowlists)
                && Objects.equals(egressProfile, that.egressProfile)
                && Objects.equals(extraFqdns, that.extraFqdns)
                && Objects.equals(llmProviders, that.llmProviders)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowlists, egressProfile, extraFqdns, llmProviders, additionalProperties);
    }

    @Override
    public String toString() {
        return "DevWorkstationNetworkResponse{"
                + "allowlists="
                + allowlists
                + ", egressProfile="
                + egressProfile
                + ", extraFqdns="
                + extraFqdns
                + ", llmProviders="
                + llmProviders
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DevWorkstationNetworkResponse}. */
    public static final class Builder {
        private List<String> allowlists;
        private String egressProfile;
        private List<String> extraFqdns;
        private List<String> llmProviders;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code allowlists} property.
         *
         * @param allowlists the value
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = Utils.mutableList(allowlists);
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            if (this.allowlists == null) {
                this.allowlists = new ArrayList<>();
            }
            this.allowlists.add(item);
            return this;
        }

        /**
         * The {@code egress_profile} property.
         *
         * @param egressProfile the value
         * @return this builder
         */
        public Builder egressProfile(String egressProfile) {
            this.egressProfile = egressProfile;
            return this;
        }

        /**
         * The {@code extra_fqdns} property.
         *
         * @param extraFqdns the value
         * @return this builder
         */
        public Builder extraFqdns(List<String> extraFqdns) {
            this.extraFqdns = Utils.mutableList(extraFqdns);
            return this;
        }

        /**
         * Adds an item to {@code extra_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraFqdnsItem(String item) {
            if (this.extraFqdns == null) {
                this.extraFqdns = new ArrayList<>();
            }
            this.extraFqdns.add(item);
            return this;
        }

        /**
         * The {@code llm_providers} property.
         *
         * @param llmProviders the value
         * @return this builder
         */
        public Builder llmProviders(List<String> llmProviders) {
            this.llmProviders = Utils.mutableList(llmProviders);
            return this;
        }

        /**
         * Adds an item to {@code llm_providers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLlmProvidersItem(String item) {
            if (this.llmProviders == null) {
                this.llmProviders = new ArrayList<>();
            }
            this.llmProviders.add(item);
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
         * The {@code DevWorkstationNetworkResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DevWorkstationNetworkResponse build() {
            Utils.checkRequired(allowlists, "allowlists");
            Utils.checkRequired(egressProfile, "egress_profile");
            Utils.checkRequired(extraFqdns, "extra_fqdns");
            Utils.checkRequired(llmProviders, "llm_providers");
            return new DevWorkstationNetworkResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code DevWorkstationNetworkResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DevWorkstationNetworkResponse fromJson(String json) {
        return Utils.parse(json, DevWorkstationNetworkResponse.class);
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
