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
 * What the caller must do next to hold a usable preview capability.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuthorizePreviewResponse {
    @JsonProperty("handoff_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> handoffUrl = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuthorizePreviewResponse() {}

    private AuthorizePreviewResponse(Builder builder) {
        this.handoffUrl = builder.handoffUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuthorizePreviewResponse}.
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
        builder.handoffUrl = handoffUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>null</code> when previews live one label under the console host: the response already
     * carries the capability cookie, scoped to the console host, and the browser sends it to the
     * preview subdomain on its own.
     *
     * <p>Non-null when the platform pins previews to a parent of their own. The console origin
     * cannot then set a cookie the preview host would receive, so the capability is handed over
     * instead: load this URL once (a <code>fetch</code> is enough — nothing needs to be read from
     * the response) and the preview host answers with a **host-only** cookie. It is
     * protocol-relative (<code>//host/path</code>), because the console cannot see the
     * browser-facing scheme through the proxy chain; resolve it against the document.
     *
     * <p>Short-lived by design — spend it immediately.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> handoffUrl() {
        return handoffUrl.asOptional();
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
        AuthorizePreviewResponse that = (AuthorizePreviewResponse) o;
        return Objects.equals(handoffUrl, that.handoffUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(handoffUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "AuthorizePreviewResponse{"
                + "handoffUrl="
                + handoffUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuthorizePreviewResponse}. */
    public static final class Builder {
        private JsonField<String> handoffUrl = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>null</code> when previews live one label under the console host: the response
         * already carries the capability cookie, scoped to the console host, and the browser sends
         * it to the preview subdomain on its own.
         *
         * <p>Non-null when the platform pins previews to a parent of their own. The console origin
         * cannot then set a cookie the preview host would receive, so the capability is handed over
         * instead: load this URL once (a <code>fetch</code> is enough — nothing needs to be read
         * from the response) and the preview host answers with a **host-only** cookie. It is
         * protocol-relative (<code>//host/path</code>), because the console cannot see the
         * browser-facing scheme through the proxy chain; resolve it against the document.
         *
         * <p>Short-lived by design — spend it immediately.
         *
         * @param handoffUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder handoffUrl(String handoffUrl) {
            this.handoffUrl = JsonField.ofNullable(handoffUrl);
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
         * The {@code AuthorizePreviewResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuthorizePreviewResponse build() {
            return new AuthorizePreviewResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuthorizePreviewResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuthorizePreviewResponse fromJson(String json) {
        return Utils.parse(json, AuthorizePreviewResponse.class);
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
