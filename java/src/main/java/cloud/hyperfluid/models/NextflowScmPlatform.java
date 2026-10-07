// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils.ToQueryParam;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Map;
import java.util.Objects;

/**
 * Git hosting platforms Nextflow's SCM file knows. Serialised lowercase, which is also the spelling
 * Nextflow expects in <code>platform = '…'</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class NextflowScmPlatform implements ToQueryParam {
    /** The value {@code "github"}. */
    public static final NextflowScmPlatform GITHUB =
            new NextflowScmPlatform("github", Value.GITHUB);

    /** The value {@code "gitlab"}. */
    public static final NextflowScmPlatform GITLAB =
            new NextflowScmPlatform("gitlab", Value.GITLAB);

    /** The value {@code "gitea"}. */
    public static final NextflowScmPlatform GITEA = new NextflowScmPlatform("gitea", Value.GITEA);

    /** The value {@code "bitbucket"}. */
    public static final NextflowScmPlatform BITBUCKET =
            new NextflowScmPlatform("bitbucket", Value.BITBUCKET);

    private static final Map<String, NextflowScmPlatform> constants =
            Map.ofEntries(
                    Map.entry("github", GITHUB),
                    Map.entry("gitlab", GITLAB),
                    Map.entry("gitea", GITEA),
                    Map.entry("bitbucket", BITBUCKET));

    private final String value;
    private final Value variant;

    private NextflowScmPlatform(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown NextflowScmPlatform holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static NextflowScmPlatform of(String value) {
        NextflowScmPlatform constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new NextflowScmPlatform(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws cloud.hyperfluid.exceptions.InvalidDataException when this version of the SDK does
     *     not know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown NextflowScmPlatform: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof NextflowScmPlatform
                && Objects.equals(value, ((NextflowScmPlatform) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code GITHUB} constant. */
        GITHUB,
        /** The {@code GITLAB} constant. */
        GITLAB,
        /** The {@code GITEA} constant. */
        GITEA,
        /** The {@code BITBUCKET} constant. */
        BITBUCKET
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GITHUB} constant. */
        GITHUB,
        /** The {@code GITLAB} constant. */
        GITLAB,
        /** The {@code GITEA} constant. */
        GITEA,
        /** The {@code BITBUCKET} constant. */
        BITBUCKET,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
