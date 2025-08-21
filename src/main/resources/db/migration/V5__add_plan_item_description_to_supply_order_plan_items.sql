-- Add plan_item_description column to supply_order_plan_items table
-- This column will store the concatenated description of plan name and item name separated by underscore

ALTER TABLE supply_order_plan_items 
ADD COLUMN plan_item_description VARCHAR(500);

-- Add comment to explain the purpose of the column
COMMENT ON COLUMN supply_order_plan_items.plan_item_description IS 'Concatenated description of plan name and item name separated by underscore (e.g., Plan_General_Item_Principal)';