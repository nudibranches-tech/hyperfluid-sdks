// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the organization's model catalog (<c>sort</c> on
/// <c>GET .../sapience/model-catalog</c>). The cockpit's listing also sorts by the
/// platform's decision; a tenant only ever sees models that are sold, so that
/// column is not offered here.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelCatalogSort>))]
public readonly partial record struct ModelCatalogSort(string Value) : IStringEnum<ModelCatalogSort>
{
    /// <summary><c>model</c></summary>
    public static ModelCatalogSort Model { get; } = new("model");

    /// <summary><c>context_length</c></summary>
    public static ModelCatalogSort ContextLength { get; } = new("context_length");

    /// <summary><c>prompt_price</c></summary>
    public static ModelCatalogSort PromptPrice { get; } = new("prompt_price");

    /// <summary><c>completion_price</c></summary>
    public static ModelCatalogSort CompletionPrice { get; } = new("completion_price");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "model" or "context_length" or "prompt_price" or "completion_price";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>model</c></summary>
        public const string Model = "model";

        /// <summary><c>context_length</c></summary>
        public const string ContextLength = "context_length";

        /// <summary><c>prompt_price</c></summary>
        public const string PromptPrice = "prompt_price";

        /// <summary><c>completion_price</c></summary>
        public const string CompletionPrice = "completion_price";
    }

    static ModelCatalogSort IStringEnum<ModelCatalogSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelCatalogSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
