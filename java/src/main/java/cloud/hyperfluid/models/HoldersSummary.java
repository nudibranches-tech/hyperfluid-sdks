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
 * Who already holds what is asked on the scope.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HoldersSummary {
    @JsonProperty("direct")
    private Integer direct;

    @JsonProperty("names")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PersonName>> names = JsonField.missing();

    @JsonProperty("via_group")
    private Integer viaGroup;

    @JsonProperty("via_role")
    private Integer viaRole;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HoldersSummary() {}

    private HoldersSummary(Builder builder) {
        this.direct = builder.direct;
        this.names = builder.names.map(Utils::copyList);
        this.viaGroup = builder.viaGroup;
        this.viaRole = builder.viaRole;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HoldersSummary}.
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
        builder.direct = direct;
        builder.names = names.map(Utils::mutableList);
        builder.viaGroup = viaGroup;
        builder.viaRole = viaRole;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Members holding it only through a grant of their own.
     *
     * @return the value, never null
     */
    public Integer direct() {
        return Utils.required(direct, "direct");
    }

    /**
     * Their names, only for a viewer who holds <code>grant:read</code> on the scope.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PersonName>> names() {
        return names.asOptional();
    }

    /**
     * Members holding it only through a group.
     *
     * @return the value, never null
     */
    public Integer viaGroup() {
        return Utils.required(viaGroup, "via_group");
    }

    /**
     * Members holding it through a role binding (an organization-wide role included), each counted
     * once.
     *
     * @return the value, never null
     */
    public Integer viaRole() {
        return Utils.required(viaRole, "via_role");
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
        HoldersSummary that = (HoldersSummary) o;
        return Objects.equals(direct, that.direct)
                && Objects.equals(names, that.names)
                && Objects.equals(viaGroup, that.viaGroup)
                && Objects.equals(viaRole, that.viaRole)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(direct, names, viaGroup, viaRole, additionalProperties);
    }

    @Override
    public String toString() {
        return "HoldersSummary{"
                + "direct="
                + direct
                + ", names="
                + names
                + ", viaGroup="
                + viaGroup
                + ", viaRole="
                + viaRole
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HoldersSummary}. */
    public static final class Builder {
        private Integer direct;
        private JsonField<List<PersonName>> names = JsonField.missing();
        private Integer viaGroup;
        private Integer viaRole;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Members holding it only through a grant of their own.
         *
         * @param direct the value
         * @return this builder
         */
        public Builder direct(Integer direct) {
            this.direct = direct;
            return this;
        }

        /**
         * Their names, only for a viewer who holds <code>grant:read</code> on the scope.
         *
         * @param names the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder names(List<PersonName> names) {
            this.names = JsonField.ofNullable(Utils.mutableList(names));
            return this;
        }

        /**
         * Adds an item to {@code names}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNamesItem(PersonName item) {
            List<PersonName> items = this.names.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.names = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Members holding it only through a group.
         *
         * @param viaGroup the value
         * @return this builder
         */
        public Builder viaGroup(Integer viaGroup) {
            this.viaGroup = viaGroup;
            return this;
        }

        /**
         * Members holding it through a role binding (an organization-wide role included), each
         * counted once.
         *
         * @param viaRole the value
         * @return this builder
         */
        public Builder viaRole(Integer viaRole) {
            this.viaRole = viaRole;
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
         * The {@code HoldersSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HoldersSummary build() {
            Utils.checkRequired(direct, "direct");
            Utils.checkRequired(viaGroup, "via_group");
            Utils.checkRequired(viaRole, "via_role");
            return new HoldersSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code HoldersSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HoldersSummary fromJson(String json) {
        return Utils.parse(json, HoldersSummary.class);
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
