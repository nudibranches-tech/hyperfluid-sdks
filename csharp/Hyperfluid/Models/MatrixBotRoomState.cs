// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where the bot stands in one of its rooms.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixBotRoomState>))]
public readonly partial record struct MatrixBotRoomState(string Value) : IStringEnum<MatrixBotRoomState>
{
    /// <summary><c>joined</c></summary>
    public static MatrixBotRoomState Joined { get; } = new("joined");

    /// <summary><c>invited</c></summary>
    public static MatrixBotRoomState Invited { get; } = new("invited");

    /// <summary><c>missing</c></summary>
    public static MatrixBotRoomState Missing { get; } = new("missing");

    /// <summary><c>cannot_post</c></summary>
    public static MatrixBotRoomState CannotPost { get; } = new("cannot_post");

    /// <summary><c>unknown</c></summary>
    public static MatrixBotRoomState Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "joined" or "invited" or "missing" or "cannot_post" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>joined</c></summary>
        public const string Joined = "joined";

        /// <summary><c>invited</c></summary>
        public const string Invited = "invited";

        /// <summary><c>missing</c></summary>
        public const string Missing = "missing";

        /// <summary><c>cannot_post</c></summary>
        public const string CannotPost = "cannot_post";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static MatrixBotRoomState IStringEnum<MatrixBotRoomState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixBotRoomState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
