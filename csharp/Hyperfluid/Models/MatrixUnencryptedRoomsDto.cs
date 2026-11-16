// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the bot answers in unencrypted rooms.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixUnencryptedRoomsDto>))]
public readonly partial record struct MatrixUnencryptedRoomsDto(string Value) : IStringEnum<MatrixUnencryptedRoomsDto>
{
    /// <summary><c>never</c></summary>
    public static MatrixUnencryptedRoomsDto Never { get; } = new("never");

    /// <summary><c>allowlisted</c></summary>
    public static MatrixUnencryptedRoomsDto Allowlisted { get; } = new("allowlisted");

    /// <summary><c>any</c></summary>
    public static MatrixUnencryptedRoomsDto Any { get; } = new("any");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "never" or "allowlisted" or "any";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>never</c></summary>
        public const string Never = "never";

        /// <summary><c>allowlisted</c></summary>
        public const string Allowlisted = "allowlisted";

        /// <summary><c>any</c></summary>
        public const string Any = "any";
    }

    static MatrixUnencryptedRoomsDto IStringEnum<MatrixUnencryptedRoomsDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixUnencryptedRoomsDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
