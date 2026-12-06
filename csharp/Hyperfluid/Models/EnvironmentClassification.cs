// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How an environment was labelled by the organization (D-C2-13). Production
/// is a label, never a guess: until an organization labels it, an environment
/// is <c>unlabelled</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EnvironmentClassification>))]
public readonly partial record struct EnvironmentClassification(string Value) : IStringEnum<EnvironmentClassification>
{
    /// <summary><c>unlabelled</c></summary>
    public static EnvironmentClassification Unlabelled { get; } = new("unlabelled");

    /// <summary><c>production</c></summary>
    public static EnvironmentClassification Production { get; } = new("production");

    /// <summary><c>staging</c></summary>
    public static EnvironmentClassification Staging { get; } = new("staging");

    /// <summary><c>development</c></summary>
    public static EnvironmentClassification Development { get; } = new("development");

    /// <summary><c>regulated</c></summary>
    public static EnvironmentClassification Regulated { get; } = new("regulated");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "unlabelled" or "production" or "staging" or "development" or "regulated";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unlabelled</c></summary>
        public const string Unlabelled = "unlabelled";

        /// <summary><c>production</c></summary>
        public const string Production = "production";

        /// <summary><c>staging</c></summary>
        public const string Staging = "staging";

        /// <summary><c>development</c></summary>
        public const string Development = "development";

        /// <summary><c>regulated</c></summary>
        public const string Regulated = "regulated";
    }

    static EnvironmentClassification IStringEnum<EnvironmentClassification>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EnvironmentClassification(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
