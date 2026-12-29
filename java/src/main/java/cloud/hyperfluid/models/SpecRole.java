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
 * A kind of person who uses the product (<code>u&lt;n&gt;</code>, shown U-n), and what they come to
 * do.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpecRole {
    @JsonProperty("comes_to")
    private List<String> comesTo;

    @JsonProperty("devices")
    private List<String> devices;

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> group = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpecRole() {}

    private SpecRole(Builder builder) {
        this.comesTo = Utils.copyList(builder.comesTo);
        this.devices = Utils.copyList(builder.devices);
        this.group = builder.group;
        this.id = builder.id;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpecRole}.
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
        builder.comesTo = Utils.mutableList(comesTo);
        builder.devices = Utils.mutableList(devices);
        builder.group = group;
        builder.id = id;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One to five short phrases.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> comesTo() {
        return Optional.ofNullable(comesTo);
    }

    /**
     * <code>desktop</code>, <code>tablet</code>, <code>phone</code>. When none is written, the
     * Screen has desktop and tablet; that default is never written into the file.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> devices() {
        return Optional.ofNullable(devices);
    }

    /**
     * The directory group its people are in: informative until the template has sign-in.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> group() {
        return group.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        SpecRole that = (SpecRole) o;
        return Objects.equals(comesTo, that.comesTo)
                && Objects.equals(devices, that.devices)
                && Objects.equals(group, that.group)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comesTo, devices, group, id, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "SpecRole{"
                + "comesTo="
                + comesTo
                + ", devices="
                + devices
                + ", group="
                + group
                + ", id="
                + id
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpecRole}. */
    public static final class Builder {
        private List<String> comesTo;
        private List<String> devices;
        private JsonField<String> group = JsonField.missing();
        private String id;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One to five short phrases.
         *
         * @param comesTo the value
         * @return this builder
         */
        public Builder comesTo(List<String> comesTo) {
            this.comesTo = Utils.mutableList(comesTo);
            return this;
        }

        /**
         * Adds an item to {@code comes_to}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComesToItem(String item) {
            if (this.comesTo == null) {
                this.comesTo = new ArrayList<>();
            }
            this.comesTo.add(item);
            return this;
        }

        /**
         * <code>desktop</code>, <code>tablet</code>, <code>phone</code>. When none is written, the
         * Screen has desktop and tablet; that default is never written into the file.
         *
         * @param devices the value
         * @return this builder
         */
        public Builder devices(List<String> devices) {
            this.devices = Utils.mutableList(devices);
            return this;
        }

        /**
         * Adds an item to {@code devices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDevicesItem(String item) {
            if (this.devices == null) {
                this.devices = new ArrayList<>();
            }
            this.devices.add(item);
            return this;
        }

        /**
         * The directory group its people are in: informative until the template has sign-in.
         *
         * @param group the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder group(String group) {
            this.group = JsonField.ofNullable(group);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code SpecRole}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpecRole build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            return new SpecRole(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpecRole}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SpecRole fromJson(String json) {
        return Utils.parse(json, SpecRole.class);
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
