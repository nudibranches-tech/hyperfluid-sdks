// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdGeneratorKind>))]
public readonly partial record struct ArgocdGeneratorKind(string Value) : IStringEnum<ArgocdGeneratorKind>
{
    /// <summary><c>application_set</c></summary>
    public static ArgocdGeneratorKind ApplicationSet { get; } = new("application_set");

    /// <summary><c>app_of_apps</c></summary>
    public static ArgocdGeneratorKind AppOfApps { get; } = new("app_of_apps");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "application_set" or "app_of_apps";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>application_set</c></summary>
        public const string ApplicationSet = "application_set";

        /// <summary><c>app_of_apps</c></summary>
        public const string AppOfApps = "app_of_apps";
    }

    static ArgocdGeneratorKind IStringEnum<ArgocdGeneratorKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdGeneratorKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
