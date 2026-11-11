// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where an extension is, as the operator last observed it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExtensionPhase>))]
public readonly partial record struct ExtensionPhase(string Value) : IStringEnum<ExtensionPhase>
{
    /// <summary><c>installing</c></summary>
    public static ExtensionPhase Installing { get; } = new("installing");

    /// <summary><c>installed</c></summary>
    public static ExtensionPhase Installed { get; } = new("installed");

    /// <summary><c>failed</c></summary>
    public static ExtensionPhase Failed { get; } = new("failed");

    /// <summary><c>absent</c></summary>
    public static ExtensionPhase Absent { get; } = new("absent");

    /// <summary><c>unmanaged</c></summary>
    public static ExtensionPhase Unmanaged { get; } = new("unmanaged");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "installing" or "installed" or "failed" or "absent" or "unmanaged";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>installing</c></summary>
        public const string Installing = "installing";

        /// <summary><c>installed</c></summary>
        public const string Installed = "installed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>absent</c></summary>
        public const string Absent = "absent";

        /// <summary><c>unmanaged</c></summary>
        public const string Unmanaged = "unmanaged";
    }

    static ExtensionPhase IStringEnum<ExtensionPhase>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExtensionPhase(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
