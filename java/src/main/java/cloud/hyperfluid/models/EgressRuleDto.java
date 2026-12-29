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
public final class EgressRuleDto {
    @JsonProperty("cidr")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cidr = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> host = JsonField.missing();

    @JsonProperty("ports")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EgressPortDto>> ports = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressRuleDto() {}

    private EgressRuleDto(Builder builder) {
        this.cidr = builder.cidr;
        this.description = builder.description;
        this.host = builder.host;
        this.ports = builder.ports.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressRuleDto}.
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
        builder.cidr = cidr;
        builder.description = description;
        builder.host = host;
        builder.ports = ports.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An IPv4 or IPv6 CIDR outside the cluster's own ranges.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cidr() {
        return cidr.asOptional();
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
     * <code>example.com</code>, <code>*.example.com</code> (one label) or <code>**.example.com
     * </code> (any depth).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> host() {
        return host.asOptional();
    }

    /**
     * Required: at least one entry. Each entry is one item of a list.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EgressPortDto>> ports() {
        return ports.asOptional();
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
        EgressRuleDto that = (EgressRuleDto) o;
        return Objects.equals(cidr, that.cidr)
                && Objects.equals(description, that.description)
                && Objects.equals(host, that.host)
                && Objects.equals(ports, that.ports)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cidr, description, host, ports, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressRuleDto{"
                + "cidr="
                + cidr
                + ", description="
                + description
                + ", host="
                + host
                + ", ports="
                + ports
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressRuleDto}. */
    public static final class Builder {
        private JsonField<String> cidr = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> host = JsonField.missing();
        private JsonField<List<EgressPortDto>> ports = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An IPv4 or IPv6 CIDR outside the cluster's own ranges.
         *
         * @param cidr the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cidr(String cidr) {
            this.cidr = JsonField.ofNullable(cidr);
            return this;
        }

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
         * <code>example.com</code>, <code>*.example.com</code> (one label) or <code>**.example.com
         * </code> (any depth).
         *
         * @param host the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder host(String host) {
            this.host = JsonField.ofNullable(host);
            return this;
        }

        /**
         * Required: at least one entry. Each entry is one item of a list.
         *
         * @param ports the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ports(List<EgressPortDto> ports) {
            this.ports = JsonField.ofNullable(Utils.mutableList(ports));
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(EgressPortDto item) {
            List<EgressPortDto> items = this.ports.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.ports = JsonField.ofNullable(items);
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
         * The {@code EgressRuleDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressRuleDto build() {
            return new EgressRuleDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressRuleDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressRuleDto fromJson(String json) {
        return Utils.parse(json, EgressRuleDto.class);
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
