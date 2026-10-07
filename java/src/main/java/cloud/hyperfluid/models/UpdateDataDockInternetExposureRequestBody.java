// This file is @generated
package cloud.hyperfluid.models;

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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateDataDockInternetExposureRequestBody {
    @JsonProperty("expose_to_internet")
    private Boolean exposeToInternet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDataDockInternetExposureRequestBody() {}

    private UpdateDataDockInternetExposureRequestBody(Builder builder) {
        this.exposeToInternet = builder.exposeToInternet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDataDockInternetExposureRequestBody}.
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
        builder.exposeToInternet = exposeToInternet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code> prunes the public Trino Ingress: the URL the console and <code>
     * hfctl data-docks connect</code> hand out is cleared on the operator's next reconcile, and
     * native clients (JDBC, DBeaver, the Trino CLI) can no longer reach the coordinator from
     * outside the cluster — Bifrost and every in-cluster consumer are unaffected, they use the
     * Service address. <code>true</code> restores it.
     *
     * @return the value, never null
     */
    public Boolean exposeToInternet() {
        return Utils.required(exposeToInternet, "expose_to_internet");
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
        UpdateDataDockInternetExposureRequestBody that =
                (UpdateDataDockInternetExposureRequestBody) o;
        return Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(exposeToInternet, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDataDockInternetExposureRequestBody{"
                + "exposeToInternet="
                + exposeToInternet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDataDockInternetExposureRequestBody}. */
    public static final class Builder {
        private Boolean exposeToInternet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code> prunes the public Trino Ingress: the URL the console and <code>
         * hfctl data-docks connect</code> hand out is cleared on the operator's next reconcile, and
         * native clients (JDBC, DBeaver, the Trino CLI) can no longer reach the coordinator from
         * outside the cluster — Bifrost and every in-cluster consumer are unaffected, they use the
         * Service address. <code>true</code> restores it.
         *
         * @param exposeToInternet the value
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = exposeToInternet;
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
         * The {@code UpdateDataDockInternetExposureRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDataDockInternetExposureRequestBody build() {
            Utils.checkRequired(exposeToInternet, "expose_to_internet");
            return new UpdateDataDockInternetExposureRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDataDockInternetExposureRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDataDockInternetExposureRequestBody fromJson(String json) {
        return Utils.parse(json, UpdateDataDockInternetExposureRequestBody.class);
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
