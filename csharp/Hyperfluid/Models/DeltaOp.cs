// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DeltaOp>))]
public readonly partial record struct DeltaOp(string Value) : IStringEnum<DeltaOp>
{
    /// <summary><c>add</c></summary>
    public static DeltaOp Add { get; } = new("add");

    /// <summary><c>modify</c></summary>
    public static DeltaOp Modify { get; } = new("modify");

    /// <summary><c>remove</c></summary>
    public static DeltaOp Remove { get; } = new("remove");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "add" or "modify" or "remove";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>add</c></summary>
        public const string Add = "add";

        /// <summary><c>modify</c></summary>
        public const string Modify = "modify";

        /// <summary><c>remove</c></summary>
        public const string Remove = "remove";
    }

    static DeltaOp IStringEnum<DeltaOp>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DeltaOp(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
