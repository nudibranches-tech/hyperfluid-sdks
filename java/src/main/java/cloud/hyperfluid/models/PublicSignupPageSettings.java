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
 * The public read the landing, signup and invitation pages make on load.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PublicSignupPageSettings {
    @JsonProperty("background_intensity")
    private Integer backgroundIntensity;

    @JsonProperty("background_tint")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backgroundTint = JsonField.missing();

    @JsonProperty("intended_use_mode")
    private SignupFieldMode intendedUseMode;

    @JsonProperty("intended_use_options")
    private List<SignupIntendedUseOption> intendedUseOptions;

    @JsonProperty("partner_logo_urls")
    private List<String> partnerLogoUrls;

    @JsonProperty("requester_kind_mode")
    private SignupFieldMode requesterKindMode;

    @JsonProperty("requester_kind_options")
    private List<SignupRequesterKindOption> requesterKindOptions;

    @JsonProperty("size_options")
    private List<PublicSignupSizeOption> sizeOptions;

    @JsonProperty("use_case_mode")
    private SignupFieldMode useCaseMode;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PublicSignupPageSettings() {}

    private PublicSignupPageSettings(Builder builder) {
        this.backgroundIntensity = builder.backgroundIntensity;
        this.backgroundTint = builder.backgroundTint;
        this.intendedUseMode = builder.intendedUseMode;
        this.intendedUseOptions = Utils.copyList(builder.intendedUseOptions);
        this.partnerLogoUrls = Utils.copyList(builder.partnerLogoUrls);
        this.requesterKindMode = builder.requesterKindMode;
        this.requesterKindOptions = Utils.copyList(builder.requesterKindOptions);
        this.sizeOptions = Utils.copyList(builder.sizeOptions);
        this.useCaseMode = builder.useCaseMode;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PublicSignupPageSettings}.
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
        builder.backgroundIntensity = backgroundIntensity;
        builder.backgroundTint = backgroundTint;
        builder.intendedUseMode = intendedUseMode;
        builder.intendedUseOptions = Utils.mutableList(intendedUseOptions);
        builder.partnerLogoUrls = Utils.mutableList(partnerLogoUrls);
        builder.requesterKindMode = requesterKindMode;
        builder.requesterKindOptions = Utils.mutableList(requesterKindOptions);
        builder.sizeOptions = Utils.mutableList(sizeOptions);
        builder.useCaseMode = useCaseMode;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Strength of the glow behind the public pages, in percent: 0 draws no glow, 100 the strongest.
     *
     * @return the value, never null
     */
    public Integer backgroundIntensity() {
        return Utils.required(backgroundIntensity, "background_intensity");
    }

    /**
     * <code>#rrggbb</code> colour of the soft glow behind the public pages, or null for the theme
     * colour.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backgroundTint() {
        return backgroundTint.asOptional();
    }

    /**
     * The {@code intended_use_mode} property.
     *
     * @return the value, never null
     */
    public SignupFieldMode intendedUseMode() {
        return Utils.required(intendedUseMode, "intended_use_mode");
    }

    /**
     * The choices of "How do you plan to use the trial?", in display order. 1 to 5.
     *
     * @return the value, never null
     */
    public List<SignupIntendedUseOption> intendedUseOptions() {
        return Utils.required(intendedUseOptions, "intended_use_options");
    }

    /**
     * External https images shown after the Hyperfluid logo, in display order. At most 4, possibly
     * none.
     *
     * @return the value, never null
     */
    public List<String> partnerLogoUrls() {
        return Utils.required(partnerLogoUrls, "partner_logo_urls");
    }

    /**
     * The {@code requester_kind_mode} property.
     *
     * @return the value, never null
     */
    public SignupFieldMode requesterKindMode() {
        return Utils.required(requesterKindMode, "requester_kind_mode");
    }

    /**
     * The choices of "You are signing up as", in display order. 1 to 5.
     *
     * @return the value, never null
     */
    public List<SignupRequesterKindOption> requesterKindOptions() {
        return Utils.required(requesterKindOptions, "requester_kind_options");
    }

    /**
     * The sizes to pick from, in display order. Never empty.
     *
     * @return the value, never null
     */
    public List<PublicSignupSizeOption> sizeOptions() {
        return Utils.required(sizeOptions, "size_options");
    }

    /**
     * The {@code use_case_mode} property.
     *
     * @return the value, never null
     */
    public SignupFieldMode useCaseMode() {
        return Utils.required(useCaseMode, "use_case_mode");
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
        PublicSignupPageSettings that = (PublicSignupPageSettings) o;
        return Objects.equals(backgroundIntensity, that.backgroundIntensity)
                && Objects.equals(backgroundTint, that.backgroundTint)
                && Objects.equals(intendedUseMode, that.intendedUseMode)
                && Objects.equals(intendedUseOptions, that.intendedUseOptions)
                && Objects.equals(partnerLogoUrls, that.partnerLogoUrls)
                && Objects.equals(requesterKindMode, that.requesterKindMode)
                && Objects.equals(requesterKindOptions, that.requesterKindOptions)
                && Objects.equals(sizeOptions, that.sizeOptions)
                && Objects.equals(useCaseMode, that.useCaseMode)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backgroundIntensity,
                backgroundTint,
                intendedUseMode,
                intendedUseOptions,
                partnerLogoUrls,
                requesterKindMode,
                requesterKindOptions,
                sizeOptions,
                useCaseMode,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PublicSignupPageSettings{"
                + "backgroundIntensity="
                + backgroundIntensity
                + ", backgroundTint="
                + backgroundTint
                + ", intendedUseMode="
                + intendedUseMode
                + ", intendedUseOptions="
                + intendedUseOptions
                + ", partnerLogoUrls="
                + partnerLogoUrls
                + ", requesterKindMode="
                + requesterKindMode
                + ", requesterKindOptions="
                + requesterKindOptions
                + ", sizeOptions="
                + sizeOptions
                + ", useCaseMode="
                + useCaseMode
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PublicSignupPageSettings}. */
    public static final class Builder {
        private Integer backgroundIntensity;
        private JsonField<String> backgroundTint = JsonField.missing();
        private SignupFieldMode intendedUseMode;
        private List<SignupIntendedUseOption> intendedUseOptions;
        private List<String> partnerLogoUrls;
        private SignupFieldMode requesterKindMode;
        private List<SignupRequesterKindOption> requesterKindOptions;
        private List<PublicSignupSizeOption> sizeOptions;
        private SignupFieldMode useCaseMode;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Strength of the glow behind the public pages, in percent: 0 draws no glow, 100 the
         * strongest.
         *
         * @param backgroundIntensity the value
         * @return this builder
         */
        public Builder backgroundIntensity(Integer backgroundIntensity) {
            this.backgroundIntensity = backgroundIntensity;
            return this;
        }

        /**
         * <code>#rrggbb</code> colour of the soft glow behind the public pages, or null for the
         * theme colour.
         *
         * @param backgroundTint the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backgroundTint(String backgroundTint) {
            this.backgroundTint = JsonField.ofNullable(backgroundTint);
            return this;
        }

        /**
         * The {@code intended_use_mode} property.
         *
         * @param intendedUseMode the value
         * @return this builder
         */
        public Builder intendedUseMode(SignupFieldMode intendedUseMode) {
            this.intendedUseMode = intendedUseMode;
            return this;
        }

        /**
         * The choices of "How do you plan to use the trial?", in display order. 1 to 5.
         *
         * @param intendedUseOptions the value
         * @return this builder
         */
        public Builder intendedUseOptions(List<SignupIntendedUseOption> intendedUseOptions) {
            this.intendedUseOptions = Utils.mutableList(intendedUseOptions);
            return this;
        }

        /**
         * Adds an item to {@code intended_use_options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIntendedUseOptionsItem(SignupIntendedUseOption item) {
            if (this.intendedUseOptions == null) {
                this.intendedUseOptions = new ArrayList<>();
            }
            this.intendedUseOptions.add(item);
            return this;
        }

        /**
         * External https images shown after the Hyperfluid logo, in display order. At most 4,
         * possibly none.
         *
         * @param partnerLogoUrls the value
         * @return this builder
         */
        public Builder partnerLogoUrls(List<String> partnerLogoUrls) {
            this.partnerLogoUrls = Utils.mutableList(partnerLogoUrls);
            return this;
        }

        /**
         * Adds an item to {@code partner_logo_urls}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartnerLogoUrlsItem(String item) {
            if (this.partnerLogoUrls == null) {
                this.partnerLogoUrls = new ArrayList<>();
            }
            this.partnerLogoUrls.add(item);
            return this;
        }

        /**
         * The {@code requester_kind_mode} property.
         *
         * @param requesterKindMode the value
         * @return this builder
         */
        public Builder requesterKindMode(SignupFieldMode requesterKindMode) {
            this.requesterKindMode = requesterKindMode;
            return this;
        }

        /**
         * The choices of "You are signing up as", in display order. 1 to 5.
         *
         * @param requesterKindOptions the value
         * @return this builder
         */
        public Builder requesterKindOptions(List<SignupRequesterKindOption> requesterKindOptions) {
            this.requesterKindOptions = Utils.mutableList(requesterKindOptions);
            return this;
        }

        /**
         * Adds an item to {@code requester_kind_options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRequesterKindOptionsItem(SignupRequesterKindOption item) {
            if (this.requesterKindOptions == null) {
                this.requesterKindOptions = new ArrayList<>();
            }
            this.requesterKindOptions.add(item);
            return this;
        }

        /**
         * The sizes to pick from, in display order. Never empty.
         *
         * @param sizeOptions the value
         * @return this builder
         */
        public Builder sizeOptions(List<PublicSignupSizeOption> sizeOptions) {
            this.sizeOptions = Utils.mutableList(sizeOptions);
            return this;
        }

        /**
         * Adds an item to {@code size_options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSizeOptionsItem(PublicSignupSizeOption item) {
            if (this.sizeOptions == null) {
                this.sizeOptions = new ArrayList<>();
            }
            this.sizeOptions.add(item);
            return this;
        }

        /**
         * The {@code use_case_mode} property.
         *
         * @param useCaseMode the value
         * @return this builder
         */
        public Builder useCaseMode(SignupFieldMode useCaseMode) {
            this.useCaseMode = useCaseMode;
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
         * The {@code PublicSignupPageSettings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PublicSignupPageSettings build() {
            Utils.checkRequired(backgroundIntensity, "background_intensity");
            Utils.checkRequired(intendedUseMode, "intended_use_mode");
            Utils.checkRequired(intendedUseOptions, "intended_use_options");
            Utils.checkRequired(partnerLogoUrls, "partner_logo_urls");
            Utils.checkRequired(requesterKindMode, "requester_kind_mode");
            Utils.checkRequired(requesterKindOptions, "requester_kind_options");
            Utils.checkRequired(sizeOptions, "size_options");
            Utils.checkRequired(useCaseMode, "use_case_mode");
            return new PublicSignupPageSettings(this);
        }
    }

    /**
     * Parse {@code json} as {@code PublicSignupPageSettings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PublicSignupPageSettings fromJson(String json) {
        return Utils.parse(json, PublicSignupPageSettings.class);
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
