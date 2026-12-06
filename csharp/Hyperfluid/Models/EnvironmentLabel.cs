// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How an organization labelled an environment. The wire value is the TEXT
/// stored under the CHECK of <c>harbor_governance.classification</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EnvironmentLabel>))]
public readonly partial record struct EnvironmentLabel(string Value) : IStringEnum<EnvironmentLabel>
{
    /// <summary><c>production</c></summary>
    public static EnvironmentLabel Production { get; } = new("production");

    /// <summary><c>staging</c></summary>
    public static EnvironmentLabel Staging { get; } = new("staging");

    /// <summary><c>development</c></summary>
    public static EnvironmentLabel Development { get; } = new("development");

    /// <summary><c>regulated</c></summary>
    public static EnvironmentLabel Regulated { get; } = new("regulated");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "production" or "staging" or "development" or "regulated";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>production</c></summary>
        public const string Production = "production";

        /// <summary><c>staging</c></summary>
        public const string Staging = "staging";

        /// <summary><c>development</c></summary>
        public const string Development = "development";

        /// <summary><c>regulated</c></summary>
        public const string Regulated = "regulated";
    }

    static EnvironmentLabel IStringEnum<EnvironmentLabel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EnvironmentLabel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
