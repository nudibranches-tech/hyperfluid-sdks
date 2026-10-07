// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Role of a normalized chat message. Opencode emits <c>user</c> / <c>assistant</c>;
/// anything else (system, tool) is collapsed to <c>assistant</c> for the MVP
/// rendering, which only distinguishes the two bubbles.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MessageRole>))]
public readonly partial record struct MessageRole(string Value) : IStringEnum<MessageRole>
{
    /// <summary><c>user</c></summary>
    public static MessageRole User { get; } = new("user");

    /// <summary><c>assistant</c></summary>
    public static MessageRole Assistant { get; } = new("assistant");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "assistant";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>assistant</c></summary>
        public const string Assistant = "assistant";
    }

    static MessageRole IStringEnum<MessageRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MessageRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
