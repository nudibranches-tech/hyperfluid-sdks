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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Partial update of a workstation's egress network settings. Every field is optional; only present
 * fields are applied to the CR <code>spec.network</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDevWorkstationNetworkRequest {
    @JsonProperty("allowlists")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> allowlists = JsonField.missing();

    @JsonProperty("egress_profile")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> egressProfile = JsonField.missing();

    @JsonProperty("extra_fqdns")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> extraFqdns = JsonField.missing();

    @JsonProperty("llm_providers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> llmProviders = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDevWorkstationNetworkRequest() {}

    private UpdateDevWorkstationNetworkRequest(Builder builder) {
        this.allowlists = builder.allowlists.map(Utils::copyList);
        this.egressProfile = builder.egressProfile;
        this.extraFqdns = builder.extraFqdns.map(Utils::copyList);
        this.llmProviders = builder.llmProviders.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDevWorkstationNetworkRequest}.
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
        builder.allowlists = allowlists.map(Utils::mutableList);
        builder.egressProfile = egressProfile;
        builder.extraFqdns = extraFqdns.map(Utils::mutableList);
        builder.llmProviders = llmProviders.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replaces the workstation's referenced <code>EgressAllowlist</code> names when present. Each
     * must exist in the workstation's harbor namespace.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> allowlists() {
        return allowlists.asOptional();
    }

    /**
     * Egress allow-list profile: <code>default</code> | <code>restricted</code> | <code>extended
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> egressProfile() {
        return egressProfile.asOptional();
    }

    /**
     * Replaces the workstation's extra FQDNs when present.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> extraFqdns() {
        return extraFqdns.asOptional();
    }

    /**
     * Replaces the workstation's selected managed LLM providers when present.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> llmProviders() {
        return llmProviders.asOptional();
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
        UpdateDevWorkstationNetworkRequest that = (UpdateDevWorkstationNetworkRequest) o;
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
        return "UpdateDevWorkstationNetworkRequest{"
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

    /** Builds {@link UpdateDevWorkstationNetworkRequest}. */
    public static final class Builder {
        private JsonField<List<String>> allowlists = JsonField.missing();
        private JsonField<String> egressProfile = JsonField.missing();
        private JsonField<List<String>> extraFqdns = JsonField.missing();
        private JsonField<List<String>> llmProviders = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replaces the workstation's referenced <code>EgressAllowlist</code> names when present.
         * Each must exist in the workstation's harbor namespace.
         *
         * @param allowlists the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowlists(List<String> allowlists) {
            this.allowlists = JsonField.ofNullable(Utils.mutableList(allowlists));
            return this;
        }

        /**
         * Adds an item to {@code allowlists}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowlistsItem(String item) {
            List<String> items = this.allowlists.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.allowlists = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Egress allow-list profile: <code>default</code> | <code>restricted</code> | <code>
         * extended</code>.
         *
         * @param egressProfile the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egressProfile(String egressProfile) {
            this.egressProfile = JsonField.ofNullable(egressProfile);
            return this;
        }

        /**
         * Replaces the workstation's extra FQDNs when present.
         *
         * @param extraFqdns the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder extraFqdns(List<String> extraFqdns) {
            this.extraFqdns = JsonField.ofNullable(Utils.mutableList(extraFqdns));
            return this;
        }

        /**
         * Adds an item to {@code extra_fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExtraFqdnsItem(String item) {
            List<String> items = this.extraFqdns.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.extraFqdns = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Replaces the workstation's selected managed LLM providers when present.
         *
         * @param llmProviders the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder llmProviders(List<String> llmProviders) {
            this.llmProviders = JsonField.ofNullable(Utils.mutableList(llmProviders));
            return this;
        }

        /**
         * Adds an item to {@code llm_providers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLlmProvidersItem(String item) {
            List<String> items = this.llmProviders.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.llmProviders = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code UpdateDevWorkstationNetworkRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDevWorkstationNetworkRequest build() {
            return new UpdateDevWorkstationNetworkRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDevWorkstationNetworkRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDevWorkstationNetworkRequest fromJson(String json) {
        return Utils.parse(json, UpdateDevWorkstationNetworkRequest.class);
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
