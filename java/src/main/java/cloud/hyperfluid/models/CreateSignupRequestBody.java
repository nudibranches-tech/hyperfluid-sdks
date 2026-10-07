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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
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
    private IntendedUse intendedUse;

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationName = JsonField.missing();

    @JsonProperty("requested_size")
    private RequestedSize requestedSize;

    @JsonProperty("requester_kind")
    private RequesterKind requesterKind;

    @JsonProperty("use_case")
    private String useCase;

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
     * The {@code intended_use} property.
     *
     * @return the value, never null
     */
    public IntendedUse intendedUse() {
        return Utils.required(intendedUse, "intended_use");
    }

    /**
     * Company/institution name; expected (but not strictly required) when <code>requester_kind
     * </code> isn't <code>personal</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationName() {
        return organizationName.asOptional();
    }

    /**
     * The {@code requested_size} property.
     *
     * @return the value, never null
     */
    public RequestedSize requestedSize() {
        return Utils.required(requestedSize, "requested_size");
    }

    /**
     * The {@code requester_kind} property.
     *
     * @return the value, never null
     */
    public RequesterKind requesterKind() {
        return Utils.required(requesterKind, "requester_kind");
    }

    /**
     * The {@code use_case} property.
     *
     * @return the value, never null
     */
    public String useCase() {
        return Utils.required(useCase, "use_case");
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
        private IntendedUse intendedUse;
        private JsonField<String> organizationName = JsonField.missing();
        private RequestedSize requestedSize;
        private RequesterKind requesterKind;
        private String useCase;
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
         * The {@code intended_use} property.
         *
         * @param intendedUse the value
         * @return this builder
         */
        public Builder intendedUse(IntendedUse intendedUse) {
            this.intendedUse = intendedUse;
            return this;
        }

        /**
         * Company/institution name; expected (but not strictly required) when <code>requester_kind
         * </code> isn't <code>personal</code>.
         *
         * @param organizationName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = JsonField.ofNullable(organizationName);
            return this;
        }

        /**
         * The {@code requested_size} property.
         *
         * @param requestedSize the value
         * @return this builder
         */
        public Builder requestedSize(RequestedSize requestedSize) {
            this.requestedSize = requestedSize;
            return this;
        }

        /**
         * The {@code requester_kind} property.
         *
         * @param requesterKind the value
         * @return this builder
         */
        public Builder requesterKind(RequesterKind requesterKind) {
            this.requesterKind = requesterKind;
            return this;
        }

        /**
         * The {@code use_case} property.
         *
         * @param useCase the value
         * @return this builder
         */
        public Builder useCase(String useCase) {
            this.useCase = useCase;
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
            Utils.checkRequired(intendedUse, "intended_use");
            Utils.checkRequired(requestedSize, "requested_size");
            Utils.checkRequired(requesterKind, "requester_kind");
            Utils.checkRequired(useCase, "use_case");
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
