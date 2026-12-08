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
public final class CreateSecretRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SecretScope> scope = JsonField.missing();

    @JsonProperty("secret_type")
    private SecretType secretType;

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("value")
    private Object value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSecretRequestBody() {}

    private CreateSecretRequestBody(Builder builder) {
        this.description = builder.description;
        this.name = builder.name;
        this.scope = builder.scope;
        this.secretType = builder.secretType;
        this.tags = Utils.copyList(builder.tags);
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSecretRequestBody}.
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
        builder.name = name;
        builder.scope = scope;
        builder.secretType = secretType;
        builder.tags = Utils.mutableList(tags);
        builder.value = value;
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
     * Hierarchical name, <code>/</code>-separated (<code>prod/db</code>). Max 255 characters and 10
     * segments of at least 3 characters each.
     *
     * <p>With <code>scope: user</code> this is a **leaf**: the stored name becomes <code>
     * users/&lt;your oidc sub&gt;/&lt;name&gt;</code>, so the budget left for it is 212 characters
     * and 8 segments. <code>users</code> is a reserved top-level segment and is refused in either
     * scope. Every response echoes the full stored name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SecretScope> scope() {
        return scope.asOptional();
    }

    /**
     * The {@code secret_type} property.
     *
     * @return the value, never null
     */
    public SecretType secretType() {
        return Utils.required(secretType, "secret_type");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
    }

    /**
     * The value itself, in the shape <code>secret_type</code> calls for: a JSON string for <code>
     * plaintext</code>, any JSON document for <code>json</code>, <code>{auths: {&lt;registry&gt;:
     * {username, password, auth}}}</code> for <code>oci_registry_config</code>, and <code>
     * {provider,
     * token, username?, base_url?}</code> for <code>scm_credential</code>. A value of another shape
     * is refused with a <code>400</code>. Not the <code>{type, value}</code> object the value
     * endpoint answers with: that form is still accepted for <code>plaintext</code> and <code>json
     * </code>, for clients written against it, and stored as the bare value.
     *
     * @return the value, never null
     */
    public Object value() {
        return Utils.required(value, "value");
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
        CreateSecretRequestBody that = (CreateSecretRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(scope, that.scope)
                && Objects.equals(secretType, that.secretType)
                && Objects.equals(tags, that.tags)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, name, scope, secretType, tags, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSecretRequestBody{"
                + "description="
                + description
                + ", name="
                + name
                + ", scope="
                + scope
                + ", secretType="
                + secretType
                + ", tags="
                + tags
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSecretRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private String name;
        private JsonField<SecretScope> scope = JsonField.missing();
        private SecretType secretType;
        private List<String> tags;
        private Object value;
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
         * Hierarchical name, <code>/</code>-separated (<code>prod/db</code>). Max 255 characters
         * and 10 segments of at least 3 characters each.
         *
         * <p>With <code>scope: user</code> this is a **leaf**: the stored name becomes <code>
         * users/&lt;your oidc sub&gt;/&lt;name&gt;</code>, so the budget left for it is 212
         * characters and 8 segments. <code>users</code> is a reserved top-level segment and is
         * refused in either scope. Every response echoes the full stored name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scope(SecretScope scope) {
            this.scope = JsonField.ofNullable(scope);
            return this;
        }

        /**
         * The {@code secret_type} property.
         *
         * @param secretType the value
         * @return this builder
         */
        public Builder secretType(SecretType secretType) {
            this.secretType = secretType;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * The value itself, in the shape <code>secret_type</code> calls for: a JSON string for
         * <code>plaintext</code>, any JSON document for <code>json</code>, <code>
         * {auths: {&lt;registry&gt;:
         * {username, password, auth}}}</code> for <code>oci_registry_config</code>, and <code>
         * {provider,
         * token, username?, base_url?}</code> for <code>scm_credential</code>. A value of another
         * shape is refused with a <code>400</code>. Not the <code>{type, value}</code> object the
         * value endpoint answers with: that form is still accepted for <code>plaintext</code> and
         * <code>json</code>, for clients written against it, and stored as the bare value.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(Object value) {
            this.value = value;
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
         * The {@code CreateSecretRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSecretRequestBody build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(secretType, "secret_type");
            Utils.checkRequired(value, "value");
            return new CreateSecretRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSecretRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSecretRequestBody fromJson(String json) {
        return Utils.parse(json, CreateSecretRequestBody.class);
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
