// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TransferOperation>))]
public readonly partial record struct TransferOperation(string Value) : IStringEnum<TransferOperation>
{
    /// <summary><c>copy</c></summary>
    public static TransferOperation Copy { get; } = new("copy");

    /// <summary><c>move</c></summary>
    public static TransferOperation Move { get; } = new("move");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "copy" or "move";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>copy</c></summary>
        public const string Copy = "copy";

        /// <summary><c>move</c></summary>
        public const string Move = "move";
    }

    static TransferOperation IStringEnum<TransferOperation>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TransferOperation(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
