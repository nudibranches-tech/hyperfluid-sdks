// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The layer that refuses a right or a limit above the ceiling.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CeilingLayer>))]
public readonly partial record struct CeilingLayer(string Value) : IStringEnum<CeilingLayer>
{
    /// <summary><c>install</c></summary>
    public static CeilingLayer Install { get; } = new("install");

    /// <summary><c>platform</c></summary>
    public static CeilingLayer Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "install" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>install</c></summary>
        public const string Install = "install";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static CeilingLayer IStringEnum<CeilingLayer>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CeilingLayer(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
