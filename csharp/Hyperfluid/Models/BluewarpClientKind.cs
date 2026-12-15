// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>client</c> of the mint body.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BluewarpClientKind>))]
public readonly partial record struct BluewarpClientKind(string Value) : IStringEnum<BluewarpClientKind>
{
    /// <summary><c>web</c></summary>
    public static BluewarpClientKind Web { get; } = new("web");

    /// <summary><c>native</c></summary>
    public static BluewarpClientKind Native { get; } = new("native");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "web" or "native";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>web</c></summary>
        public const string Web = "web";

        /// <summary><c>native</c></summary>
        public const string Native = "native";
    }

    static BluewarpClientKind IStringEnum<BluewarpClientKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpClientKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
