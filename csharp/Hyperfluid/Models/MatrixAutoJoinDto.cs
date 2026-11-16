// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which invitations the bot accepts.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixAutoJoinDto>))]
public readonly partial record struct MatrixAutoJoinDto(string Value) : IStringEnum<MatrixAutoJoinDto>
{
    /// <summary><c>allowlisted</c></summary>
    public static MatrixAutoJoinDto Allowlisted { get; } = new("allowlisted");

    /// <summary><c>invited</c></summary>
    public static MatrixAutoJoinDto Invited { get; } = new("invited");

    /// <summary><c>never</c></summary>
    public static MatrixAutoJoinDto Never { get; } = new("never");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "allowlisted" or "invited" or "never";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allowlisted</c></summary>
        public const string Allowlisted = "allowlisted";

        /// <summary><c>invited</c></summary>
        public const string Invited = "invited";

        /// <summary><c>never</c></summary>
        public const string Never = "never";
    }

    static MatrixAutoJoinDto IStringEnum<MatrixAutoJoinDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixAutoJoinDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
