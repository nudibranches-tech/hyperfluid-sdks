// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DeploymentPlace>))]
public readonly partial record struct DeploymentPlace(string Value) : IStringEnum<DeploymentPlace>
{
    /// <summary><c>preview</c></summary>
    public static DeploymentPlace Preview { get; } = new("preview");

    /// <summary><c>staging</c></summary>
    public static DeploymentPlace Staging { get; } = new("staging");

    /// <summary><c>production</c></summary>
    public static DeploymentPlace Production { get; } = new("production");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "preview" or "staging" or "production";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>preview</c></summary>
        public const string Preview = "preview";

        /// <summary><c>staging</c></summary>
        public const string Staging = "staging";

        /// <summary><c>production</c></summary>
        public const string Production = "production";
    }

    static DeploymentPlace IStringEnum<DeploymentPlace>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DeploymentPlace(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
