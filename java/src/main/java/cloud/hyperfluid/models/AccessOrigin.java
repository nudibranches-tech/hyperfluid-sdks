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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Who wrote the access, and how.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = AccessOrigin.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = AccessOrigin.Request.class, name = "request"),
    @JsonSubTypes.Type(value = AccessOrigin.Direct.class, name = "direct"),
    @JsonSubTypes.Type(value = AccessOrigin.Invitation.class, name = "invitation"),
    @JsonSubTypes.Type(value = AccessOrigin.System.class, name = "system"),
    @JsonSubTypes.Type(value = AccessOrigin.Unknown.class, name = "unknown")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class AccessOrigin {

    private AccessOrigin() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code request} variant.
     *
     * @return whether it is
     */
    public final boolean isRequest() {
        return this instanceof Request;
    }

    /**
     * This value as the {@code request} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Request asRequest() {
        if (this instanceof Request) {
            return (Request) this;
        }
        throw new IllegalStateException("not the request variant: " + kind());
    }

    /**
     * Whether this is the {@code direct} variant.
     *
     * @return whether it is
     */
    public final boolean isDirect() {
        return this instanceof Direct;
    }

    /**
     * This value as the {@code direct} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Direct asDirect() {
        if (this instanceof Direct) {
            return (Direct) this;
        }
        throw new IllegalStateException("not the direct variant: " + kind());
    }

    /**
     * Whether this is the {@code invitation} variant.
     *
     * @return whether it is
     */
    public final boolean isInvitation() {
        return this instanceof Invitation;
    }

    /**
     * This value as the {@code invitation} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Invitation asInvitation() {
        if (this instanceof Invitation) {
            return (Invitation) this;
        }
        throw new IllegalStateException("not the invitation variant: " + kind());
    }

    /**
     * Whether this is the {@code system} variant.
     *
     * @return whether it is
     */
    public final boolean isSystem() {
        return this instanceof System;
    }

    /**
     * This value as the {@code system} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final System asSystem() {
        if (this instanceof System) {
            return (System) this;
        }
        throw new IllegalStateException("not the system variant: " + kind());
    }

    /**
     * Whether this is the {@code unknown} variant.
     *
     * @return whether it is
     */
    public final boolean isUnknown() {
        return this instanceof Unknown;
    }

    /**
     * This value as the {@code unknown} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unknown asUnknown() {
        if (this instanceof Unknown) {
            return (Unknown) this;
        }
        throw new IllegalStateException("not the unknown variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code request} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRequest(AccessOriginRequestVariant value);

        /**
         * Visits the {@code direct} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDirect(AccessOriginDirectVariant value);

        /**
         * Visits the {@code invitation} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvitation(AccessOriginInvitationVariant value);

        /**
         * Visits the {@code system} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSystem(AccessOriginSystemVariant value);

        /**
         * Visits the {@code unknown} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUnknown(AccessOriginUnknownVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown AccessOrigin variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code AccessOrigin}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessOrigin fromJson(String json) {
        return Utils.parse(json, AccessOrigin.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code request} variant. */
    @JsonTypeName("request")
    public static final class Request extends AccessOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AccessOriginRequestVariant data;

        private Request() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Request(AccessOriginRequestVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Request of(AccessOriginRequestVariant data) {
            return new Request(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "request";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AccessOriginRequestVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Request that = (Request) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Request{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRequest(data);
        }
    }

    /** The {@code direct} variant. */
    @JsonTypeName("direct")
    public static final class Direct extends AccessOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AccessOriginDirectVariant data;

        private Direct() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Direct(AccessOriginDirectVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Direct of(AccessOriginDirectVariant data) {
            return new Direct(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "direct";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AccessOriginDirectVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Direct that = (Direct) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Direct{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDirect(data);
        }
    }

    /** The {@code invitation} variant. */
    @JsonTypeName("invitation")
    public static final class Invitation extends AccessOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AccessOriginInvitationVariant data;

        private Invitation() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Invitation(AccessOriginInvitationVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Invitation of(AccessOriginInvitationVariant data) {
            return new Invitation(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "invitation";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AccessOriginInvitationVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Invitation that = (Invitation) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Invitation{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvitation(data);
        }
    }

    /** The {@code system} variant. */
    @JsonTypeName("system")
    public static final class System extends AccessOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AccessOriginSystemVariant data;

        private System() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public System(AccessOriginSystemVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static System of(AccessOriginSystemVariant data) {
            return new System(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "system";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AccessOriginSystemVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            System that = (System) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "System{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSystem(data);
        }
    }

    /** The {@code unknown} variant. */
    @JsonTypeName("unknown")
    public static final class Unknown extends AccessOrigin {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private AccessOriginUnknownVariant data;

        private Unknown() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Unknown(AccessOriginUnknownVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Unknown of(AccessOriginUnknownVariant data) {
            return new Unknown(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "unknown";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AccessOriginUnknownVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unknown that = (Unknown) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Unknown{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends AccessOrigin {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
