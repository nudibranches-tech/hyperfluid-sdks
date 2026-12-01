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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeNetworkDto {
    @JsonProperty("access")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeNetworkAccessDto> access = JsonField.missing();

    @JsonProperty("allowed_domains")
    private List<String> allowedDomains;

    @JsonProperty("package_managers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> packageManagers = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeNetworkDto() {}

    private CodeNetworkDto(Builder builder) {
        this.access = builder.access;
        this.allowedDomains = Utils.copyList(builder.allowedDomains);
        this.packageManagers = builder.packageManagers;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeNetworkDto}.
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
        builder.access = access;
        builder.allowedDomains = Utils.mutableList(allowedDomains);
        builder.packageManagers = packageManagers;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeNetworkAccessDto> access() {
        return access.asOptional();
    }

    /**
     * The {@code allowed_domains} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedDomains() {
        return Optional.ofNullable(allowedDomains);
    }

    /**
     * <code>limited</code> only; absent = on.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> packageManagers() {
        return packageManagers.asOptional();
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
        CodeNetworkDto that = (CodeNetworkDto) o;
        return Objects.equals(access, that.access)
                && Objects.equals(allowedDomains, that.allowedDomains)
                && Objects.equals(packageManagers, that.packageManagers)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, allowedDomains, packageManagers, additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeNetworkDto{"
                + "access="
                + access
                + ", allowedDomains="
                + allowedDomains
                + ", packageManagers="
                + packageManagers
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeNetworkDto}. */
    public static final class Builder {
        private JsonField<CodeNetworkAccessDto> access = JsonField.missing();
        private List<String> allowedDomains;
        private JsonField<Boolean> packageManagers = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder access(CodeNetworkAccessDto access) {
            this.access = JsonField.ofNullable(access);
            return this;
        }

        /**
         * The {@code allowed_domains} property.
         *
         * @param allowedDomains the value
         * @return this builder
         */
        public Builder allowedDomains(List<String> allowedDomains) {
            this.allowedDomains = Utils.mutableList(allowedDomains);
            return this;
        }

        /**
         * Adds an item to {@code allowed_domains}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedDomainsItem(String item) {
            if (this.allowedDomains == null) {
                this.allowedDomains = new ArrayList<>();
            }
            this.allowedDomains.add(item);
            return this;
        }

        /**
         * <code>limited</code> only; absent = on.
         *
         * @param packageManagers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder packageManagers(Boolean packageManagers) {
            this.packageManagers = JsonField.ofNullable(packageManagers);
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
         * The {@code CodeNetworkDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeNetworkDto build() {
            return new CodeNetworkDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeNetworkDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeNetworkDto fromJson(String json) {
        return Utils.parse(json, CodeNetworkDto.class);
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
