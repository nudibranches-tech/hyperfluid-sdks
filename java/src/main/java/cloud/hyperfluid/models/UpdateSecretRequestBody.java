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
public final class UpdateSecretRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("scm_token")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scmToken = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("value")
    private Object value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateSecretRequestBody() {}

    private UpdateSecretRequestBody(Builder builder) {
        this.description = builder.description;
        this.scmToken = builder.scmToken;
        this.tags = builder.tags.map(Utils::copyList);
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateSecretRequestBody}.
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
        builder.scmToken = scmToken;
        builder.tags = tags.map(Utils::mutableList);
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>null</code> clears the description; absent keeps the current value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Rotate the token of an <code>scm_credential</code> secret and keep everything else it holds
     * (provider, username, instance URL, environment). Write-only: the browser never reads the
     * stored credential back, so a rotation does not need to rebuild the object it replaces.
     * Mutually exclusive with <code>value</code>, accepted alone, and only for <code>scm_credential
     * </code> secrets. 1 to 4096 bytes with no whitespace or control characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scmToken() {
        return scmToken.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
    }

    /**
     * A new value, in the shape the secret's type calls for (see the create request); a value of
     * another shape is refused with a <code>400</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> value() {
        return Optional.ofNullable(value);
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
        UpdateSecretRequestBody that = (UpdateSecretRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(scmToken, that.scmToken)
                && Objects.equals(tags, that.tags)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, scmToken, tags, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateSecretRequestBody{"
                + "description="
                + description
                + ", scmToken="
                + scmToken
                + ", tags="
                + tags
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateSecretRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> scmToken = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private Object value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>null</code> clears the description; absent keeps the current value.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Rotate the token of an <code>scm_credential</code> secret and keep everything else it
         * holds (provider, username, instance URL, environment). Write-only: the browser never
         * reads the stored credential back, so a rotation does not need to rebuild the object it
         * replaces. Mutually exclusive with <code>value</code>, accepted alone, and only for <code>
         * scm_credential</code> secrets. 1 to 4096 bytes with no whitespace or control characters.
         *
         * @param scmToken the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scmToken(String scmToken) {
            this.scmToken = JsonField.ofNullable(scmToken);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * A new value, in the shape the secret's type calls for (see the create request); a value
         * of another shape is refused with a <code>400</code>.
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
         * The {@code UpdateSecretRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateSecretRequestBody build() {
            return new UpdateSecretRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateSecretRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateSecretRequestBody fromJson(String json) {
        return Utils.parse(json, UpdateSecretRequestBody.class);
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
