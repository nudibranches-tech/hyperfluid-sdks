// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whose rule gives the organization its class on a model.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ClassSource>))]
public readonly partial record struct ClassSource(string Value) : IStringEnum<ClassSource>
{
    /// <summary><c>policy</c></summary>
    public static ClassSource Policy { get; } = new("policy");

    /// <summary><c>default</c></summary>
    public static ClassSource Default { get; } = new("default");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "policy" or "default";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>policy</c></summary>
        public const string Policy = "policy";

        /// <summary><c>default</c></summary>
        public const string Default = "default";
    }

    static ClassSource IStringEnum<ClassSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ClassSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
