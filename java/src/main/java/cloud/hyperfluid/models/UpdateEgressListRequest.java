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
public final class UpdateEgressListRequest {
    @JsonProperty("accept")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> accept = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("inherit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> inherit = JsonField.missing();

    @JsonProperty("resource_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceVersion = JsonField.missing();

    @JsonProperty("rules")
    private List<EgressRuleDto> rules;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateEgressListRequest() {}

    private UpdateEgressListRequest(Builder builder) {
        this.accept = builder.accept;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.inherit = builder.inherit;
        this.resourceVersion = builder.resourceVersion;
        this.rules = Utils.copyList(builder.rules);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateEgressListRequest}.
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
        builder.accept = accept;
        builder.description = description;
        builder.displayName = displayName;
        builder.inherit = inherit;
        builder.resourceVersion = resourceVersion;
        builder.rules = Utils.mutableList(rules);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accept} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> accept() {
        return accept.asOptional();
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
     * The {@code inherit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> inherit() {
        return inherit.asOptional();
    }

    /**
     * The <code>resource_version</code> of the list as read. When given and the list changed since,
     * nothing is written: 409 <code>concurrent_write</code>. Absent, the replacement wins.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceVersion() {
        return resourceVersion.asOptional();
    }

    /**
     * The {@code rules} property.
     *
     * @return the value, never null
     */
    public List<EgressRuleDto> rules() {
        return Utils.required(rules, "rules");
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
        UpdateEgressListRequest that = (UpdateEgressListRequest) o;
        return Objects.equals(accept, that.accept)
                && Objects.equals(description, that.description)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(inherit, that.inherit)
                && Objects.equals(resourceVersion, that.resourceVersion)
                && Objects.equals(rules, that.rules)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accept,
                description,
                displayName,
                inherit,
                resourceVersion,
                rules,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateEgressListRequest{"
                + "accept="
                + accept
                + ", description="
                + description
                + ", displayName="
                + displayName
                + ", inherit="
                + inherit
                + ", resourceVersion="
                + resourceVersion
                + ", rules="
                + rules
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateEgressListRequest}. */
    public static final class Builder {
        private JsonField<Boolean> accept = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private JsonField<Boolean> inherit = JsonField.missing();
        private JsonField<String> resourceVersion = JsonField.missing();
        private List<EgressRuleDto> rules;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accept} property.
         *
         * @param accept the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder accept(Boolean accept) {
            this.accept = JsonField.ofNullable(accept);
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
         * The {@code inherit} property.
         *
         * @param inherit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inherit(Boolean inherit) {
            this.inherit = JsonField.ofNullable(inherit);
            return this;
        }

        /**
         * The <code>resource_version</code> of the list as read. When given and the list changed
         * since, nothing is written: 409 <code>concurrent_write</code>. Absent, the replacement
         * wins.
         *
         * @param resourceVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceVersion(String resourceVersion) {
            this.resourceVersion = JsonField.ofNullable(resourceVersion);
            return this;
        }

        /**
         * The {@code rules} property.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<EgressRuleDto> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(EgressRuleDto item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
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
         * The {@code UpdateEgressListRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateEgressListRequest build() {
            Utils.checkRequired(rules, "rules");
            return new UpdateEgressListRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateEgressListRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateEgressListRequest fromJson(String json) {
        return Utils.parse(json, UpdateEgressListRequest.class);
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
