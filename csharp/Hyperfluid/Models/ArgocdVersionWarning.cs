// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdVersionWarning>))]
public readonly partial record struct ArgocdVersionWarning(string Value) : IStringEnum<ArgocdVersionWarning>
{
    /// <summary><c>ignore_application_differences_broken</c></summary>
    public static ArgocdVersionWarning IgnoreApplicationDifferencesBroken { get; } =
        new("ignore_application_differences_broken");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ignore_application_differences_broken";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ignore_application_differences_broken</c></summary>
        public const string IgnoreApplicationDifferencesBroken = "ignore_application_differences_broken";
    }

    static ArgocdVersionWarning IStringEnum<ArgocdVersionWarning>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdVersionWarning(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
