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
import java.util.UUID;

/**
 * A named, org-scoped collection of principals. Binding an access level to a group (a [<code>Grant
 * </code>] with <code>principal_type = "group"</code> and <code>principal_id</code> = this id)
 * applies that access to every member, resolved through the OPA projection.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Group {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("member_count")
    private Long memberCount;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Group() {}

    private Group(Builder builder) {
        this.description = builder.description;
        this.id = builder.id;
        this.memberCount = builder.memberCount;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Group}.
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
        builder.id = id;
        builder.memberCount = memberCount;
        builder.name = name;
        builder.organizationId = organizationId;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Number of principals (users + service accounts) in the group. Computed by every
     * group-returning query via a correlated count, so it is always populated — a query that omits
     * it fails loudly in <code>FromRow</code> rather than silently reporting 0.
     *
     * @return the value, never null
     */
    public Long memberCount() {
        return Utils.required(memberCount, "member_count");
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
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
        Group that = (Group) o;
        return Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(memberCount, that.memberCount)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, id, memberCount, name, organizationId, additionalProperties);
    }

    @Override
    public String toString() {
        return "Group{"
                + "description="
                + description
                + ", id="
                + id
                + ", memberCount="
                + memberCount
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Group}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private UUID id;
        private Long memberCount;
        private String name;
        private UUID organizationId;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Number of principals (users + service accounts) in the group. Computed by every
         * group-returning query via a correlated count, so it is always populated — a query that
         * omits it fails loudly in <code>FromRow</code> rather than silently reporting 0.
         *
         * @param memberCount the value
         * @return this builder
         */
        public Builder memberCount(Long memberCount) {
            this.memberCount = memberCount;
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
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
         * The {@code Group}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Group build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(memberCount, "member_count");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            return new Group(this);
        }
    }

    /**
     * Parse {@code json} as {@code Group}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Group fromJson(String json) {
        return Utils.parse(json, Group.class);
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
