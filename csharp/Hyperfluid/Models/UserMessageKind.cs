// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UserMessageKind>))]
public readonly partial record struct UserMessageKind(string Value) : IStringEnum<UserMessageKind>
{
    /// <summary><c>question</c></summary>
    public static UserMessageKind Question { get; } = new("question");

    /// <summary><c>steer</c></summary>
    public static UserMessageKind Steer { get; } = new("steer");

    /// <summary><c>follow_up</c></summary>
    public static UserMessageKind FollowUp { get; } = new("follow_up");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "question" or "steer" or "follow_up";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>question</c></summary>
        public const string Question = "question";

        /// <summary><c>steer</c></summary>
        public const string Steer = "steer";

        /// <summary><c>follow_up</c></summary>
        public const string FollowUp = "follow_up";
    }

    static UserMessageKind IStringEnum<UserMessageKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UserMessageKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
