// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaResourceTypeDto>))]
public readonly partial record struct KafkaResourceTypeDto(string Value) : IStringEnum<KafkaResourceTypeDto>
{
    /// <summary><c>topic</c></summary>
    public static KafkaResourceTypeDto Topic { get; } = new("topic");

    /// <summary><c>group</c></summary>
    public static KafkaResourceTypeDto Group { get; } = new("group");

    /// <summary><c>transactional_id</c></summary>
    public static KafkaResourceTypeDto TransactionalId { get; } = new("transactional_id");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "topic" or "group" or "transactional_id";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>topic</c></summary>
        public const string Topic = "topic";

        /// <summary><c>group</c></summary>
        public const string Group = "group";

        /// <summary><c>transactional_id</c></summary>
        public const string TransactionalId = "transactional_id";
    }

    static KafkaResourceTypeDto IStringEnum<KafkaResourceTypeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaResourceTypeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
