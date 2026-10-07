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
 * Request body to create or fully replace an <code>EgressAllowlist</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateOrUpdateEgressAllowlistRequest {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("fqdns")
    private List<String> fqdns;

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateOrUpdateEgressAllowlistRequest() {}

    private CreateOrUpdateEgressAllowlistRequest(Builder builder) {
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.fqdns = Utils.copyList(builder.fqdns);
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateOrUpdateEgressAllowlistRequest}.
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
        builder.description = description;
        builder.displayName = displayName;
        builder.fqdns = Utils.mutableList(fqdns);
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * FQDNs a referencing workstation may reach. <code>1..=MAX_ALLOWLIST_FQDNS</code> entries, each
     * validated by <code>egress_rules::validate_fqdn</code>.
     *
     * @return the value, never null
     */
    public List<String> fqdns() {
        return Utils.required(fqdns, "fqdns");
    }

    /**
     * Desired CRD name (must be a DNS-1123 label). When absent on create, the server derives a slug
     * from <code>display_name</code>. Ignored on update — the path <code>{name}</code> is
     * authoritative.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
        CreateOrUpdateEgressAllowlistRequest that = (CreateOrUpdateEgressAllowlistRequest) o;
        return Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(fqdns, that.fqdns)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, displayName, fqdns, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateOrUpdateEgressAllowlistRequest{"
                + "description="
                + description
                + ", displayName="
                + displayName
                + ", fqdns="
                + fqdns
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateOrUpdateEgressAllowlistRequest}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private List<String> fqdns;
        private JsonField<String> name = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * FQDNs a referencing workstation may reach. <code>1..=MAX_ALLOWLIST_FQDNS</code> entries,
         * each validated by <code>egress_rules::validate_fqdn</code>.
         *
         * @param fqdns the value
         * @return this builder
         */
        public Builder fqdns(List<String> fqdns) {
            this.fqdns = Utils.mutableList(fqdns);
            return this;
        }

        /**
         * Adds an item to {@code fqdns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFqdnsItem(String item) {
            if (this.fqdns == null) {
                this.fqdns = new ArrayList<>();
            }
            this.fqdns.add(item);
            return this;
        }

        /**
         * Desired CRD name (must be a DNS-1123 label). When absent on create, the server derives a
         * slug from <code>display_name</code>. Ignored on update — the path <code>{name}</code> is
         * authoritative.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code CreateOrUpdateEgressAllowlistRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateOrUpdateEgressAllowlistRequest build() {
            Utils.checkRequired(fqdns, "fqdns");
            return new CreateOrUpdateEgressAllowlistRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateOrUpdateEgressAllowlistRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateOrUpdateEgressAllowlistRequest fromJson(String json) {
        return Utils.parse(json, CreateOrUpdateEgressAllowlistRequest.class);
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
