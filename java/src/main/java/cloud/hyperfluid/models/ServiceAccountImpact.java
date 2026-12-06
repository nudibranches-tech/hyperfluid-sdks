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
 * The service account a <code>service_account_access</code> request is for.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ServiceAccountImpact {
    @JsonProperty("can_act_as")
    private Integer canActAs;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("sponsor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PersonName> sponsor = JsonField.missing();

    @JsonProperty("within_sponsor_access")
    private Boolean withinSponsorAccess;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ServiceAccountImpact() {}

    private ServiceAccountImpact(Builder builder) {
        this.canActAs = builder.canActAs;
        this.id = builder.id;
        this.name = builder.name;
        this.sponsor = builder.sponsor;
        this.withinSponsorAccess = builder.withinSponsorAccess;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ServiceAccountImpact}.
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
        builder.canActAs = canActAs;
        builder.id = id;
        builder.name = name;
        builder.sponsor = sponsor;
        builder.withinSponsorAccess = withinSponsorAccess;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Members who can use the account's credentials or change it.
     *
     * @return the value, never null
     */
    public Integer canActAs() {
        return Utils.required(canActAs, "can_act_as");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code sponsor} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PersonName> sponsor() {
        return sponsor.asOptional();
    }

    /**
     * Today's allows of the sponsor cover everything the request asks, for as long as it asks.
     *
     * @return the value, never null
     */
    public Boolean withinSponsorAccess() {
        return Utils.required(withinSponsorAccess, "within_sponsor_access");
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
        ServiceAccountImpact that = (ServiceAccountImpact) o;
        return Objects.equals(canActAs, that.canActAs)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(sponsor, that.sponsor)
                && Objects.equals(withinSponsorAccess, that.withinSponsorAccess)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(canActAs, id, name, sponsor, withinSponsorAccess, additionalProperties);
    }

    @Override
    public String toString() {
        return "ServiceAccountImpact{"
                + "canActAs="
                + canActAs
                + ", id="
                + id
                + ", name="
                + name
                + ", sponsor="
                + sponsor
                + ", withinSponsorAccess="
                + withinSponsorAccess
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ServiceAccountImpact}. */
    public static final class Builder {
        private Integer canActAs;
        private UUID id;
        private String name;
        private JsonField<PersonName> sponsor = JsonField.missing();
        private Boolean withinSponsorAccess;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Members who can use the account's credentials or change it.
         *
         * @param canActAs the value
         * @return this builder
         */
        public Builder canActAs(Integer canActAs) {
            this.canActAs = canActAs;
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
         * The {@code sponsor} property.
         *
         * @param sponsor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sponsor(PersonName sponsor) {
            this.sponsor = JsonField.ofNullable(sponsor);
            return this;
        }

        /**
         * Today's allows of the sponsor cover everything the request asks, for as long as it asks.
         *
         * @param withinSponsorAccess the value
         * @return this builder
         */
        public Builder withinSponsorAccess(Boolean withinSponsorAccess) {
            this.withinSponsorAccess = withinSponsorAccess;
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
         * The {@code ServiceAccountImpact}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ServiceAccountImpact build() {
            Utils.checkRequired(canActAs, "can_act_as");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(withinSponsorAccess, "within_sponsor_access");
            return new ServiceAccountImpact(this);
        }
    }

    /**
     * Parse {@code json} as {@code ServiceAccountImpact}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ServiceAccountImpact fromJson(String json) {
        return Utils.parse(json, ServiceAccountImpact.class);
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
