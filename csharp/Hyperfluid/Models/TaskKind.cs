// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a Task is for.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TaskKind>))]
public readonly partial record struct TaskKind(string Value) : IStringEnum<TaskKind>
{
    /// <summary><c>implement</c></summary>
    public static TaskKind Implement { get; } = new("implement");

    /// <summary><c>update_consumer</c></summary>
    public static TaskKind UpdateConsumer { get; } = new("update_consumer");

    /// <summary><c>migrate</c></summary>
    public static TaskKind Migrate { get; } = new("migrate");

    /// <summary><c>infra</c></summary>
    public static TaskKind Infra { get; } = new("infra");

    /// <summary><c>review</c></summary>
    public static TaskKind Review { get; } = new("review");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "implement" or "update_consumer" or "migrate" or "infra" or "review";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>implement</c></summary>
        public const string Implement = "implement";

        /// <summary><c>update_consumer</c></summary>
        public const string UpdateConsumer = "update_consumer";

        /// <summary><c>migrate</c></summary>
        public const string Migrate = "migrate";

        /// <summary><c>infra</c></summary>
        public const string Infra = "infra";

        /// <summary><c>review</c></summary>
        public const string Review = "review";
    }

    static TaskKind IStringEnum<TaskKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TaskKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
