// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NodeKind>))]
public readonly partial record struct NodeKind(string Value) : IStringEnum<NodeKind>
{
    /// <summary><c>group</c></summary>
    public static NodeKind Group { get; } = new("group");

    /// <summary><c>product</c></summary>
    public static NodeKind Product { get; } = new("product");

    /// <summary><c>part</c></summary>
    public static NodeKind Part { get; } = new("part");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "group" or "product" or "part";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>group</c></summary>
        public const string Group = "group";

        /// <summary><c>product</c></summary>
        public const string Product = "product";

        /// <summary><c>part</c></summary>
        public const string Part = "part";
    }

    static NodeKind IStringEnum<NodeKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NodeKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
