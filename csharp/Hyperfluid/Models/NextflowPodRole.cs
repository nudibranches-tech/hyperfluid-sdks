// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Role of a pod in a Nextflow environment, to read the logs of one role only.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NextflowPodRole>))]
public readonly partial record struct NextflowPodRole(string Value) : IStringEnum<NextflowPodRole>
{
    /// <summary><c>head</c></summary>
    public static NextflowPodRole Head { get; } = new("head");

    /// <summary><c>task</c></summary>
    public static NextflowPodRole Task { get; } = new("task");

    /// <summary><c>cleanup</c></summary>
    public static NextflowPodRole Cleanup { get; } = new("cleanup");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "head" or "task" or "cleanup";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>head</c></summary>
        public const string Head = "head";

        /// <summary><c>task</c></summary>
        public const string Task = "task";

        /// <summary><c>cleanup</c></summary>
        public const string Cleanup = "cleanup";
    }

    static NextflowPodRole IStringEnum<NextflowPodRole>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NextflowPodRole(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
