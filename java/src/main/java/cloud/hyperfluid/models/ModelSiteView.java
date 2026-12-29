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
 * Wire shape of <code>ModelSite</code> with the share as a percentage, so the console does not
 * format a fraction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelSiteView {
    @JsonProperty("backends_ready")
    private Integer backendsReady;

    @JsonProperty("backends_total")
    private Integer backendsTotal;

    @JsonProperty("cache_isolated")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cacheIsolated = JsonField.missing();

    @JsonProperty("certifications")
    private List<String> certifications;

    @JsonProperty("country")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> country = JsonField.missing();

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("home")
    private Boolean home;

    @JsonProperty("lendable_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lendablePercent = JsonField.missing();

    @JsonProperty("reachable")
    private Boolean reachable;

    @JsonProperty("region")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> region = JsonField.missing();

    @JsonProperty("site")
    private String site;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelSiteView() {}

    private ModelSiteView(Builder builder) {
        this.backendsReady = builder.backendsReady;
        this.backendsTotal = builder.backendsTotal;
        this.cacheIsolated = builder.cacheIsolated;
        this.certifications = Utils.copyList(builder.certifications);
        this.country = builder.country;
        this.displayName = builder.displayName;
        this.home = builder.home;
        this.lendablePercent = builder.lendablePercent;
        this.reachable = builder.reachable;
        this.region = builder.region;
        this.site = builder.site;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelSiteView}.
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
        builder.backendsReady = backendsReady;
        builder.backendsTotal = backendsTotal;
        builder.cacheIsolated = cacheIsolated;
        builder.certifications = Utils.mutableList(certifications);
        builder.country = country;
        builder.displayName = displayName;
        builder.home = home;
        builder.lendablePercent = lendablePercent;
        builder.reachable = reachable;
        builder.region = region;
        builder.site = site;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backends_ready} property.
     *
     * @return the value, never null
     */
    public Integer backendsReady() {
        return Utils.required(backendsReady, "backends_ready");
    }

    /**
     * The {@code backends_total} property.
     *
     * @return the value, never null
     */
    public Integer backendsTotal() {
        return Utils.required(backendsTotal, "backends_total");
    }

    /**
     * Whether every backend of the site for this model partitions its prompt cache per
     * organization, as a probe verified: <code>true</code> when all are verified, <code>false
     * </code> when one is not, <code>null</code> when the console cannot tell (the gateway did not
     * answer, or lists no backend of the site for the model). Read from the gateway's cache
     * isolation state. Carries no endpoint and no backend name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> cacheIsolated() {
        return cacheIsolated.asOptional();
    }

    /**
     * The {@code certifications} property.
     *
     * @return the value, never null
     */
    public List<String> certifications() {
        return Utils.required(certifications, "certifications");
    }

    /**
     * The {@code country} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> country() {
        return country.asOptional();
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
     * The {@code home} property.
     *
     * @return the value, never null
     */
    public Boolean home() {
        return Utils.required(home, "home");
    }

    /**
     * Percent of the site's capacity other organizations may hold, 0 to 100.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lendablePercent() {
        return lendablePercent.asOptional();
    }

    /**
     * The {@code reachable} property.
     *
     * @return the value, never null
     */
    public Boolean reachable() {
        return Utils.required(reachable, "reachable");
    }

    /**
     * The {@code region} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> region() {
        return region.asOptional();
    }

    /**
     * The {@code site} property.
     *
     * @return the value, never null
     */
    public String site() {
        return Utils.required(site, "site");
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
        ModelSiteView that = (ModelSiteView) o;
        return Objects.equals(backendsReady, that.backendsReady)
                && Objects.equals(backendsTotal, that.backendsTotal)
                && Objects.equals(cacheIsolated, that.cacheIsolated)
                && Objects.equals(certifications, that.certifications)
                && Objects.equals(country, that.country)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(home, that.home)
                && Objects.equals(lendablePercent, that.lendablePercent)
                && Objects.equals(reachable, that.reachable)
                && Objects.equals(region, that.region)
                && Objects.equals(site, that.site)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backendsReady,
                backendsTotal,
                cacheIsolated,
                certifications,
                country,
                displayName,
                home,
                lendablePercent,
                reachable,
                region,
                site,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelSiteView{"
                + "backendsReady="
                + backendsReady
                + ", backendsTotal="
                + backendsTotal
                + ", cacheIsolated="
                + cacheIsolated
                + ", certifications="
                + certifications
                + ", country="
                + country
                + ", displayName="
                + displayName
                + ", home="
                + home
                + ", lendablePercent="
                + lendablePercent
                + ", reachable="
                + reachable
                + ", region="
                + region
                + ", site="
                + site
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelSiteView}. */
    public static final class Builder {
        private Integer backendsReady;
        private Integer backendsTotal;
        private JsonField<Boolean> cacheIsolated = JsonField.missing();
        private List<String> certifications;
        private JsonField<String> country = JsonField.missing();
        private JsonField<String> displayName = JsonField.missing();
        private Boolean home;
        private JsonField<Integer> lendablePercent = JsonField.missing();
        private Boolean reachable;
        private JsonField<String> region = JsonField.missing();
        private String site;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backends_ready} property.
         *
         * @param backendsReady the value
         * @return this builder
         */
        public Builder backendsReady(Integer backendsReady) {
            this.backendsReady = backendsReady;
            return this;
        }

        /**
         * The {@code backends_total} property.
         *
         * @param backendsTotal the value
         * @return this builder
         */
        public Builder backendsTotal(Integer backendsTotal) {
            this.backendsTotal = backendsTotal;
            return this;
        }

        /**
         * Whether every backend of the site for this model partitions its prompt cache per
         * organization, as a probe verified: <code>true</code> when all are verified, <code>false
         * </code> when one is not, <code>null</code> when the console cannot tell (the gateway did
         * not answer, or lists no backend of the site for the model). Read from the gateway's cache
         * isolation state. Carries no endpoint and no backend name.
         *
         * @param cacheIsolated the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cacheIsolated(Boolean cacheIsolated) {
            this.cacheIsolated = JsonField.ofNullable(cacheIsolated);
            return this;
        }

        /**
         * The {@code certifications} property.
         *
         * @param certifications the value
         * @return this builder
         */
        public Builder certifications(List<String> certifications) {
            this.certifications = Utils.mutableList(certifications);
            return this;
        }

        /**
         * Adds an item to {@code certifications}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCertificationsItem(String item) {
            if (this.certifications == null) {
                this.certifications = new ArrayList<>();
            }
            this.certifications.add(item);
            return this;
        }

        /**
         * The {@code country} property.
         *
         * @param country the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder country(String country) {
            this.country = JsonField.ofNullable(country);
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
         * The {@code home} property.
         *
         * @param home the value
         * @return this builder
         */
        public Builder home(Boolean home) {
            this.home = home;
            return this;
        }

        /**
         * Percent of the site's capacity other organizations may hold, 0 to 100.
         *
         * @param lendablePercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lendablePercent(Integer lendablePercent) {
            this.lendablePercent = JsonField.ofNullable(lendablePercent);
            return this;
        }

        /**
         * The {@code reachable} property.
         *
         * @param reachable the value
         * @return this builder
         */
        public Builder reachable(Boolean reachable) {
            this.reachable = reachable;
            return this;
        }

        /**
         * The {@code region} property.
         *
         * @param region the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder region(String region) {
            this.region = JsonField.ofNullable(region);
            return this;
        }

        /**
         * The {@code site} property.
         *
         * @param site the value
         * @return this builder
         */
        public Builder site(String site) {
            this.site = site;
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
         * The {@code ModelSiteView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelSiteView build() {
            Utils.checkRequired(backendsReady, "backends_ready");
            Utils.checkRequired(backendsTotal, "backends_total");
            Utils.checkRequired(certifications, "certifications");
            Utils.checkRequired(home, "home");
            Utils.checkRequired(reachable, "reachable");
            Utils.checkRequired(site, "site");
            return new ModelSiteView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelSiteView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelSiteView fromJson(String json) {
        return Utils.parse(json, ModelSiteView.class);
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
