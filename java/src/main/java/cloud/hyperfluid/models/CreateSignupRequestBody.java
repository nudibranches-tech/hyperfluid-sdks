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

/**
 * The answers of the public signup form, checked against the signup page settings: a required field
 * must be answered, an optional one may be left out, and a hidden one is ignored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSignupRequestBody {
    @JsonProperty("email")
    private String email;

    @JsonProperty("intended_use")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> intendedUse = JsonField.missing();

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationName = JsonField.missing();

    @JsonProperty("requested_size")
    private String requestedSize;

    @JsonProperty("requester_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> requesterKind = JsonField.missing();

    @JsonProperty("use_case")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> useCase = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSignupRequestBody() {}

    private CreateSignupRequestBody(Builder builder) {
        this.email = builder.email;
        this.intendedUse = builder.intendedUse;
        this.organizationName = builder.organizationName;
        this.requestedSize = builder.requestedSize;
        this.requesterKind = builder.requesterKind;
        this.useCase = builder.useCase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSignupRequestBody}.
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
        builder.email = email;
        builder.intendedUse = intendedUse;
        builder.organizationName = organizationName;
        builder.requestedSize = requestedSize;
        builder.requesterKind = requesterKind;
        builder.useCase = useCase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code email} property.
     *
     * @return the value, never null
     */
    public String email() {
        return Utils.required(email, "email");
    }

    /**
     * The <code>key</code> of one of the "trial use" options the settings offer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> intendedUse() {
        return intendedUse.asOptional();
    }

    /**
     * Required (at most 128 characters) when the chosen requester kind asks for an organization
     * name; ignored otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationName() {
        return organizationName.asOptional();
    }

    /**
     * The <code>key</code> of one of the size options the signup page settings offer.
     *
     * @return the value, never null
     */
    public String requestedSize() {
        return Utils.required(requestedSize, "requested_size");
    }

    /**
     * The <code>key</code> of one of the "signing up as" options the settings offer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> requesterKind() {
        return requesterKind.asOptional();
    }

    /**
     * At most 2000 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> useCase() {
        return useCase.asOptional();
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
        CreateSignupRequestBody that = (CreateSignupRequestBody) o;
        return Objects.equals(email, that.email)
                && Objects.equals(intendedUse, that.intendedUse)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(requestedSize, that.requestedSize)
                && Objects.equals(requesterKind, that.requesterKind)
                && Objects.equals(useCase, that.useCase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                email,
                intendedUse,
                organizationName,
                requestedSize,
                requesterKind,
                useCase,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSignupRequestBody{"
                + "email="
                + email
                + ", intendedUse="
                + intendedUse
                + ", organizationName="
                + organizationName
                + ", requestedSize="
                + requestedSize
                + ", requesterKind="
                + requesterKind
                + ", useCase="
                + useCase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSignupRequestBody}. */
    public static final class Builder {
        private String email;
        private JsonField<String> intendedUse = JsonField.missing();
        private JsonField<String> organizationName = JsonField.missing();
        private String requestedSize;
        private JsonField<String> requesterKind = JsonField.missing();
        private JsonField<String> useCase = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code email} property.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * The <code>key</code> of one of the "trial use" options the settings offer.
         *
         * @param intendedUse the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder intendedUse(String intendedUse) {
            this.intendedUse = JsonField.ofNullable(intendedUse);
            return this;
        }

        /**
         * Required (at most 128 characters) when the chosen requester kind asks for an organization
         * name; ignored otherwise.
         *
         * @param organizationName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = JsonField.ofNullable(organizationName);
            return this;
        }

        /**
         * The <code>key</code> of one of the size options the signup page settings offer.
         *
         * @param requestedSize the value
         * @return this builder
         */
        public Builder requestedSize(String requestedSize) {
            this.requestedSize = requestedSize;
            return this;
        }

        /**
         * The <code>key</code> of one of the "signing up as" options the settings offer.
         *
         * @param requesterKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requesterKind(String requesterKind) {
            this.requesterKind = JsonField.ofNullable(requesterKind);
            return this;
        }

        /**
         * At most 2000 characters.
         *
         * @param useCase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder useCase(String useCase) {
            this.useCase = JsonField.ofNullable(useCase);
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
         * The {@code CreateSignupRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSignupRequestBody build() {
            Utils.checkRequired(email, "email");
            Utils.checkRequired(requestedSize, "requested_size");
            return new CreateSignupRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSignupRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSignupRequestBody fromJson(String json) {
        return Utils.parse(json, CreateSignupRequestBody.class);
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
